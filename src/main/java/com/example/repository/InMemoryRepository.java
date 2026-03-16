package com.example.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 2] Generic 구현체 — InMemoryRepository<T, ID>
 * ════════════════════════════════════════════════════════
 *
 * BaseRepository<T, ID>의 구현체
 * DB 대신 메모리(HashMap)에 데이터를 저장
 *
 * ── 핵심 포인트: Function<T, ID> 주입 ──────────────────
 *
 *   저장소는 save()를 할 때 ID가 필요하지만 저장소 자체는 T가 무엇인지, ID를 어떻게 꺼내는지 모르는 상태
 *   해결책: ID 추출 방법을 외부에서 함수로 주입
 *
 *   Function<T, ID> extractId
 *     = T(엔티티)를 받아서 ID를 꺼내주는 함수
 *
 *   생성 예:
 *     new InMemoryRepository<>(User::getId)
 *     → extractId = user -> user.getId()
 *
 *     new InMemoryRepository<>(Product::getCode)
 *     → extractId = product -> product.getCode()
 *
 *   save() 내부:
 *     ID id = extractId.apply(entity);  ← 함수 실행 → ID 추출
 *     store.put(id, entity);            ← Map에 저장
 *
 * ── 전체 흐름 ───────────────────────────────────────────
 *
 *   [생성]
 *   InMemoryRepository<User, Long> repo =
 *       new InMemoryRepository<>(User::getId);
 *         ↓
 *   store = {}  (빈 ConcurrentHashMap)
 *   extractId = user -> user.getId()
 *
 *   [save]
 *   repo.save(new User(1L, "Alice", "alice@example.com"))
 *         ↓
 *   extractId.apply(user) → 1L
 *   store.put(1L, user)
 *   store = { 1L → User{id=1, name=Alice} }
 *
 *   [findById]
 *   repo.findById(1L)
 *         ↓
 *   store.get(1L) → User{id=1, name=Alice}
 *   Optional.of(user) 반환
 *
 * ── 실무 활용 ───────────────────────────────────────────
 *
 *   - 단위 테스트용 Fake Repository (DB 없이 테스트)
 *   - 인메모리 캐시 저장소
 *   - 프로토타입/개발 초기 단계의 임시 저장소
 */
public class InMemoryRepository<T, ID> implements BaseRepository<T, ID> {

    // 실제 데이터를 저장하는 Map: key=ID, value=엔티티
    // ConcurrentHashMap: 멀티스레드 환경에서도 안전
    private final Map<ID, T> store = new ConcurrentHashMap<>();

    // 엔티티에서 ID를 꺼내는 함수 (외부에서 주입)
    // 예: User::getId, Product::getCode
    private final Function<T, ID> extractId;

    public InMemoryRepository(Function<T, ID> extractId) {
        this.extractId = extractId;
    }

    @Override
    public T save(T entity) {
        ID id = extractId.apply(entity);  // 주입된 함수로 ID 추출
        store.put(id, entity);
        return entity;
    }

    @Override
    public Optional<T> findById(ID id) {
        // store.get(id)가 null이면 Optional.empty() 반환
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<T> findAll() {
        // Map의 values()를 새 List로 복사해서 반환 (방어적 복사)
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(ID id) {
        store.remove(id);
    }
}
