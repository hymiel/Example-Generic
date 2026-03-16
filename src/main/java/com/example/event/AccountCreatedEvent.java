package com.example.event;

/**
 * ════════════════════════════════════════════════════════
 * [이벤트 모델] AccountCreatedEvent
 * ════════════════════════════════════════════════════════
 *
 * "계정이 생성되었다"는 도메인 이벤트
 *
 * ── 이벤트 패턴에서의 역할 ──────────────────────────────
 *
 *   EventPublisher<AccountCreatedEvent>
 *     → 이 이벤트를 발행
 *
 *   EventHandler<AccountCreatedEvent>  (= AccountCreatedHandler)
 *     → 이 이벤트를 수신해서 처리
 *
 *   여기서 T = AccountCreatedEvent로 고정
 *
 * ── 이벤트 객체 설계 원칙 ───────────────────────────────
 *
 *   - 불변(Immutable): 발행 후 변경되면 안 됩니다. (final 필드)
 *   - 필요한 정보만 담기: 핸들러가 처리에 필요한 최소 데이터
 *
 * ── 실무 확장 예 ─────────────────────────────────────────
 *
 *   실무에서는 이벤트에 공통 필드(타임스탬프, 이벤트 ID)를 추가
 *
 *   abstract class DomainEvent {
 *       private final String eventId = UUID.randomUUID().toString();
 *       private final Instant occurredAt = Instant.now();
 *   }
 *   class AccountCreatedEvent extends DomainEvent { ... }
 */
public class AccountCreatedEvent {

    private final Long accountId;
    private final String email;

    public AccountCreatedEvent(Long accountId, String email) {
        this.accountId = accountId;
        this.email = email;
    }

    public Long getAccountId() {
        return accountId;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "AccountCreatedEvent{" +
                "accountId=" + accountId +
                ", email='" + email + '\'' +
                '}';
    }
}
