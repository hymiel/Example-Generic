package com.example.factory;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 7] Generic Factory 인터페이스 — GenericFactory<T>
 * ════════════════════════════════════════════════════════
 *
 * 객체 생성 로직을 Generic으로 추상화
 *
 * ── 왜 Factory 패턴을 Generic으로? ──────────────────────
 *
 *   객체 생성은 자주 반복되는 로직
 *   특히 기본값 세팅, 복잡한 초기화, 테스트 데이터 생성 등은 생성 로직을 분리하면 재사용성이 높아짐
 *
 *   GenericFactory<T>를 쓰면:
 *     GenericFactory<User>    → User 생성 전담
 *     GenericFactory<Product> → Product 생성 전담
 *     → 같은 인터페이스로 다양한 객체 생성 전략을 표현
 *
 * ── Java 표준 라이브러리와의 연결 ───────────────────────
 *
 *   java.util.function.Supplier<T>와 구조가 동일
 *
 *   Supplier<T>:        T get()
 *   GenericFactory<T>:  T create()
 *
 *   실무에서는 보통 Supplier<T>를 직접 쓰거나,
 *   의미가 명확하도록 이처럼 이름을 가진 인터페이스를 정의
 *
 * ── 람다 활용 ────────────────────────────────────────────
 *
 *   @FunctionalInterface를 붙이지 않았지만, 추상 메서드가 하나이므로 람다로 구현 가능
 *
 *   GenericFactory<User> factory =
 *       () -> new User(System.currentTimeMillis(), "guest", "guest@example.com");
 */
public interface GenericFactory<T> {

    /**
     * 새 인스턴스를 생성해서 반환
     * @return 생성된 T 타입 인스턴스
     */
    T create();
}
