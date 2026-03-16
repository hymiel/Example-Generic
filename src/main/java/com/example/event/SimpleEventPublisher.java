package com.example.event;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 6] Generic 구현체 — SimpleEventPublisher<T>
 * ════════════════════════════════════════════════════════
 *
 * EventPublisher<T>의 가장 단순한 구현체
 * 실제 메시지 브로커 없이 콘솔 출력으로 이벤트 발행을 시뮬레이션
 *
 * ── 클래스 선언 읽는 법 ──────────────────────────────────
 *
 *   public class SimpleEventPublisher<T> implements EventPublisher<T>
 *                                    ^^^                          ^^^
 *                                    클래스 T                인터페이스도 같은 T 사용
 *
 *   T를 클래스와 인터페이스 양쪽에 연결
 *   SimpleEventPublisher<AccountCreatedEvent>로 만들면
 *   EventPublisher<AccountCreatedEvent>가 됨
 *
 * ── 확장 예 ──────────────────────────────────────────────
 *
 *   이 구조의 장점은 나중에 구현체만 교체
 *
 *   // 지금
 *   EventPublisher<AccountCreatedEvent> publisher =
 *       new SimpleEventPublisher<>();
 *
 *   // 실무 (Kafka 연동)
 *   EventPublisher<AccountCreatedEvent> publisher =
 *       new KafkaEventPublisher<>("account-created-topic");
 *
 *   → 호출하는 쪽 코드는 변경 없이 구현체만 변경
 *     (OCP: 개방-폐쇄 원칙)
 */
public class SimpleEventPublisher<T> implements EventPublisher<T> {

    /**
     * 이벤트 콘솔 출력
     * (실무에서는 Kafka, RabbitMQ 등으로 전송)
     */
    @Override
    public void publish(T event) {
        System.out.println("[Event Published] " + event);
    }
}
