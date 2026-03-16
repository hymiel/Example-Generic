package com.example.service;

import com.example.model.User;
import com.example.repository.BaseRepository;
import com.example.response.Result;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 8-B] 도메인 특화 서비스 — UserService
 * ════════════════════════════════════════════════════════
 *
 * Generic 인터페이스가 아닌, User 전용 서비스
 * BaseRepository<User, Long>에 의존하며, User 도메인에 특화된 비즈니스 로직
 *
 * ── GenericCrudService vs UserService ───────────────────
 *
 *   GenericCrudService<User, Long>
 *     - 어떤 도메인에도 쓸 수 있는 범용 CRUD
 *     - 도메인 특화 로직 없음
 *
 *   UserService (이 클래스)
 *     - User 전용
 *     - 도메인 특화 메서드 추가 가능
 *       예: findByEmail(), blockUser(), resetPassword()
 *
 *   실무에서는 보통 UserService처럼 도메인 전용 서비스를 만들고, GenericCrudService를 상속하거나 내부에서 위임
 *
 * ── 인터페이스에 의존하는 이유 ──────────────────────────
 *
 *   private final BaseRepository<User, Long> userRepository;
 *                 ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
 *                 구체 클래스(InMemoryRepository)가 아닌 인터페이스에 의존
 *
 *   장점:
 *     - 테스트 시 FakeRepository로 교체 가능
 *     - 실무 전환 시 JpaRepository로 교체 가능
 *     - UserService 코드는 변경 불필요 (DIP: 의존 역전 원칙)
 *
 * ── findUser() 흐름 ──────────────────────────────────────
 *
 *   findUser(1L)
 *     → userRepository.findById(1L)   [BaseRepository 호출]
 *       → store.get(1L)               [InMemoryRepository 내부]
 *         ├── User 있음 → Optional.of(user) → Result.ok(user)
 *         └── User 없음 → Optional.empty()  → Result.fail("...")
 */
public class UserService {

    // 구체 구현체가 아닌 인터페이스에 의존 → 교체 용이
    private final BaseRepository<User, Long> userRepository;

    public UserService(BaseRepository<User, Long> userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * ID로 사용자를 조회
     *
     * 예외를 던지는 대신 Result<User>로 성공/실패를 표현
     *
     * @param id 조회할 사용자 ID
     * @return Result.ok(user) 또는 Result.fail(errorMessage)
     */
    public Result<User> findUser(Long id) {
        return userRepository.findById(id)
                .map(Result::ok)
                .orElseGet(() -> Result.fail("사용자를 찾을 수 없습니다. id=" + id));
    }
}
