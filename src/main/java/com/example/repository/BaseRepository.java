package com.example.repository;

import java.util.List;
import java.util.Optional;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 2] Generic 인터페이스 — BaseRepository<T, ID>
 * ════════════════════════════════════════════════════════
 *
 * Generic 인터페이스의 가장 대표적인 실무 패턴
 * Spring Data JPA의 JpaRepository<T, ID>가 이 구조와 동일
 *
 * ── 타입 파라미터 ────────────────────────────────────────
 *
 *   T  = 저장할 엔티티 타입
 *   ID = 식별자(PK) 타입
 *
 *   사용 예:
 *     BaseRepository<User,    Long>    → 사용자 저장소, ID는 Long
 *     BaseRepository<Product, String>  → 상품 저장소, ID는 String(code)
 *
 * ── Generic이 없었다면 ───────────────────────────────────
 *
 *   interface UserRepository {
 *       User save(User entity);
 *       Optional<User> findById(Long id);
 *       ...
 *   }
 *
 *   interface ProductRepository {
 *       Product save(Product entity);
 *       Optional<Product> findById(String id);
 *       ...
 *   }
 *
 *   → 메서드 시그니처가 동일한데 타입만 달라서 중복이 발생
 *   → Generic 인터페이스 하나로 두 저장소를 모두 표현 가능
 *
 * ── Optional<T> 반환 이유 ────────────────────────────────
 *
 *   findById는 데이터가 없을 수 있으므로 Optional로 감싸고 호출자가 null 체크 대신 Optional API를 사용하도록 강제
 *
 *   findById(1L)
 *     .map(Result::ok)           ← 있으면 Result.ok(user)
 *     .orElseGet(() -> Result.fail("없음"))  ← 없으면 실패
 */
public interface BaseRepository<T, ID> {

    /**
     * 엔티티를 저장하고 저장된 엔티티를 반환
     * (JPA의 save()와 동일한 계약)
     */
    T save(T entity);

    /**
     * ID로 엔티티를 조회합니다.
     * 존재하지 않으면 Optional.empty()를 반환
     */
    Optional<T> findById(ID id);

    /**
     * 저장된 모든 엔티티를 반환
     */
    List<T> findAll();

    /**
     * ID에 해당하는 엔티티를 삭제
     */
    void deleteById(ID id);
}
