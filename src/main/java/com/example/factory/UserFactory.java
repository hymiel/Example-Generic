package com.example.factory;

import com.example.model.User;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 7] Generic Factory 구현체 — UserFactory
 * ════════════════════════════════════════════════════════
 *
 * GenericFactory<User>를 구현하는 구체 팩토리
 *
 * ── 구현 방법 ────────────────────────────────────────────
 *
 *   implements GenericFactory<User>
 *                              ^^^^
 *                              T = User 로 고정
 *
 *   create() 반환 타입이 User가 됨
 *
 * ── 이 팩토리가 유용한 상황 ──────────────────────────────
 *
 *   1. 기본값이 필요한 User 생성
 *      (new User(...)를 여러 곳에 반복 작성하지 않아도 됨)
 *
 *   2. 테스트 데이터 생성
 *      UserFactory factory = new UserFactory();
 *      User testUser = factory.create();
 *
 *   3. 생성 로직이 변경될 때 UserFactory만 수정
 *
 * ── GenericFactory<T>를 사용하는 공통 로직 예 ──────────
 *
 *   // T가 무엇이든 10개 생성
 *   public static <T> List<T> createBatch(GenericFactory<T> factory, int count) {
 *       List<T> result = new ArrayList<>();
 *       for (int i = 0; i < count; i++) {
 *           result.add(factory.create());
 *       }
 *       return result;
 *   }
 *
 *   createBatch(new UserFactory(), 10)    → User 10개
 *   createBatch(new ProductFactory(), 5)  → Product 5개
 *   → 팩토리만 교체하면 같은 로직으로 다른 타입 생성 가능
 */
public class UserFactory implements GenericFactory<User> {

    /**
     * 기본값이 세팅된 User를 생성
     *
     * id: 현재 시각 기반 (고유값 보장 목적)
     * name, email: 기본값
     */
    @Override
    public User create() {
        return new User(
                System.currentTimeMillis(),
                "default-user",
                "default@example.com"
        );
    }
}
