package com.example.event;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 6] Generic 인터페이스 — EventPublisher<T>
 * ════════════════════════════════════════════════════════
 *
 * 이벤트 발행 역할을 Generic으로 추상화
 *
 * ── 구조 ────────────────────────────────────────────────
 *
 *   EventPublisher<T>           ← 인터페이스 (발행자 계약)
 *     └── SimpleEventPublisher<T>  ← 구현체 (콘솔 출력)
 *     └── KafkaEventPublisher<T>   ← (실무) Kafka에 메시지 발행
 *
 * ── 사용 예 ──────────────────────────────────────────────
 *
 *   EventPublisher<AccountCreatedEvent> publisher =
 *       new SimpleEventPublisher<>();
 *   publisher.publish(new AccountCreatedEvent(1001L, "alice@example.com"));
 *
 * ── EventHandler<T>와의 차이 ────────────────────────────
 *
 *   EventPublisher<T>: 이벤트를 보내는 쪽 (Producer)
 *   EventHandler<T>:   이벤트를 받아서 처리하는 쪽 (Consumer)
 *
 *   흐름: [이벤트 발생] → Publisher.publish() → [전달] → Handler.handle()
 *
 * ── 실무 연결 ───────────────────────────────────────────
 *
 *   Spring의 ApplicationEventPublisher
 *   Kafka Producer
 *   RabbitMQ MessageTemplate
 *   모두 이 구조와 동일한 발행자 패턴
 */
public interface EventPublisher<T> {

    /**
     * 이벤트를 발행
     *
     * @param event 발행할 이벤트 객체
     */
    void publish(T event);
}
