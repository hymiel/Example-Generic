package com.example.model;

/**
 * ════════════════════════════════════════════════════════
 * [모델] AdminUser  (User 하위 타입)
 * ════════════════════════════════════════════════════════
 *
 * User를 상속하는 클래스
 *
 * Generic에서 상속 계층이 중요한 이유:
 *
 *   ┌───────────────────────────────────────────────────┐
 *   │  List<AdminUser>는 List<User>가 아니다!           │
 *   │                                                  │
 *   │  AdminUser extends User ← 이건 맞음              │
 *   │  List<AdminUser>가 List<User>의 하위타입? ← 틀림 │
 *   │                                                 │
 *   │  이 문제를 해결하려면 와일드카드가 필요          │
 *   │  List<? extends User> 라면 AdminUser 포함 가능   │
 *   └────────────────────────────────────────────────┘
 *
 * 실무 활용:
 *   - <? extends User> 타입 파라미터에 AdminUser 전달 가능
 *   - 다형성 + Generic을 함께 이해할 수 있는 예제
 */
public class AdminUser extends User {

    private final String role;

    public AdminUser(Long id, String name, String email, String role) {
        super(id, name, email);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "AdminUser{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
