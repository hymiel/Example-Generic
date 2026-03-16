package com.example.service;

import com.example.repository.BaseRepository;
import com.example.response.Result;

import java.util.List;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 8] Generic Service 구현체 — GenericCrudService<T, ID>
 * ════════════════════════════════════════════════════════
 *
 * BaseService<T, ID>의 기본 CRUD 구현체
 * Repository만 주입받으면 어떤 도메인에도 재사용
 *
 * ── 핵심: Repository를 Generic으로 주입 ─────────────────
 *
 *   private final BaseRepository<T, ID> repository;
 *                              ^^^^^^
 *                              클래스의 T, ID와 같은 타입
 *
 *   GenericCrudService<User, Long>으로 만들면 내부 repository도 BaseRepository<User, Long>이 됨
 *
 * ── 사용 예 ──────────────────────────────────────────────
 *
 *   // User CRUD 서비스
 *   GenericCrudService<User, Long> userCrudService =
 *       new GenericCrudService<>(userRepository);
 *
 *   // Product CRUD 서비스
 *   GenericCrudService<Product, String> productCrudService =
 *       new GenericCrudService<>(productRepository);
 *
 *   → 구현 코드 없이 서비스가 만들어짐
 *
 * ── UserService와의 차이 ─────────────────────────────────
 *
 *   GenericCrudService<T, ID>: 범용 CRUD. 도메인 특화 로직 없음.
 *   UserService: User 전용. 도메인 특화 로직 추가 가능.
 *
 *   실무에서는 GenericCrudService를 상속하거나 위임하여 도메인 특화 서비스를 만드는 방식을 사용
 *
 * ── 전체 흐름 ───────────────────────────────────────────
 *
 *   create(user)
 *     → repository.save(user)
 *       → store.put(id, user)  [InMemoryRepository]
 *     → Result.ok(savedUser)
 *
 *   findById(1L)
 *     → repository.findById(1L)
 *       → Optional<User>
 *     → Optional이 있으면 → Result.ok(user)
 *     → Optional이 없으면 → Result.fail("not found")
 */
public class GenericCrudService<T, ID> implements BaseService<T, ID> {

    // 구체 구현체(InMemoryRepository)가 아닌 인터페이스에 의존
    // → 나중에 JpaRepository로 교체해도 이 클래스는 변경 불필요
    private final BaseRepository<T, ID> repository;

    public GenericCrudService(BaseRepository<T, ID> repository) {
        this.repository = repository;
    }

    @Override
    public Result<T> create(T entity) {
        T saved = repository.save(entity);
        return Result.ok(saved);
    }

    @Override
    public Result<T> findById(ID id) {
        // Optional을 Result로 변환하는 관용적 패턴
        return repository.findById(id)
                .map(Result::ok)                                                           // 있으면 ok
                .orElseGet(() -> Result.fail("Entity not found id=" + id)); // 없으면 fail
    }

    @Override
    public Result<List<T>> findAll() {
        return Result.ok(repository.findAll());
    }

    @Override
    public Result<Void> delete(ID id) {
        repository.deleteById(id);
        return Result.ok(null);  // 삭제 성공, 반환 데이터 없음
    }
}
