package com.example.event;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 6] Generic 인터페이스 구현체 — AccountCreatedHandler
 * ════════════════════════════════════════════════════════
 *
 * EventHandler<AccountCreatedEvent>를 구현하는 구체 핸들러
 *
 * ── Generic 인터페이스 구현 방법 ─────────────────────────
 *
 *   implements EventHandler<AccountCreatedEvent>
 *                            ^^^^^^^^^^^^^^^^^^
 *                            여기서 T를 구체 타입으로 지정
 *
 *   이렇게 하면 handle() 메서드의 파라미터가
 *   Object나 T가 아닌 AccountCreatedEvent로 고정
 *
 * ── 전체 이벤트 흐름 ─────────────────────────────────────
 *
 *   1. 새 계정 생성됨
 *
 *   2. EventPublisher<AccountCreatedEvent>.publish(event)
 *        └─ SimpleEventPublisher: 콘솔 출력
 *        └─ KafkaPublisher: Kafka 토픽에 발행 (실무)
 *
 *   3. EventHandler<AccountCreatedEvent>.handle(event)
 *        └─ AccountCreatedHandler (이 클래스)
 *             ├─ 환영 이메일 발송
 *             ├─ 초기 설정 세팅
 *
 *             └─ 감사 로그 기록
 *
 * ── 실무에서는 여러 핸들러가 하나의 이벤트를 처리 ──────
 *
 *   AccountCreatedEvent
 *     → WelcomeEmailHandler.handle(event)
 *     → SlackNotificationHandler.handle(event)
 *     → AuditLogHandler.handle(event)
 *
 *   모두 EventHandler<AccountCreatedEvent>를 구현
 */
public class AccountCreatedHandler implements EventHandler<AccountCreatedEvent> {

    /**
     * AccountCreatedEvent를 수신해서 처리
     *
     * 이 예제에서는 콘솔에 출력만!
     * 실무에서는 이메일 발송, DB 저장, 알림 등을 수행
     */
    @Override
    public void handle(AccountCreatedEvent event) {
        System.out.println("[AccountCreatedHandler] 이벤트 수신");
        System.out.println("  Account ID = " + event.getAccountId());
        System.out.println("  Email      = " + event.getEmail());
    }
}
