package com.example.event;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 6] Generic 인터페이스 — EventHandler<T>
 * ════════════════════════════════════════════════════════
 *
 * 이벤트를 수신해서 처리하는 역할을 Generic으로 추상화
 *
 * ── 구조 ────────────────────────────────────────────────
 *
 *   EventHandler<T>              ← 인터페이스 (핸들러 계약)
 *     └── AccountCreatedHandler  ← T = AccountCreatedEvent
 *     └── OrderCreatedHandler    ← T = OrderCreatedEvent (확장 예)
 *
 * ── Generic 인터페이스의 장점 ────────────────────────────
 *
 *   Generic이 없다면:
 *     interface AccountCreatedEventHandler { void handle(AccountCreatedEvent e); }
 *     interface OrderCreatedEventHandler   { void handle(OrderCreatedEvent e); }
 *     → 이벤트가 늘어날수록 인터페이스도 늘어남
 *
 *   Generic을 쓰면:
 *     EventHandler<AccountCreatedEvent> → 하나의 인터페이스로 모든 이벤트 처리
 *
 * ── EventPublisher<T>와 함께 보기 ───────────────────────
 *
 *   Publisher.publish(event)
 *       └─→ (이벤트 버스 or 메시지 브로커)
 *               └─→ Handler.handle(event)
 *
 *   이 흐름에서 T가 동일한 타입이어야 타입 안전성이 보장
 *   Generic 덕분에 컴파일 타임에 타입 불일치를 잡아낼 수 있음
 */
public interface EventHandler<T> {

    /**
     * 이벤트를 처리
     * @param event 처리할 이벤트 객체
     */
    void handle(T event);
}
