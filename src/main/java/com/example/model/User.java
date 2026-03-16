package com.example.model;

/**
 * ════════════════════════════════════════════════════════
 * [모델] User
 * ════════════════════════════════════════════════════════
 *
 * 이 프로젝트 전반에서 사용되는 기본 도메인 모델
 *
 * Generic 관점에서의 역할:
 *   - BaseRepository<User, Long>  → T = User, ID = Long
 *   - GenericMapper<User, UserDto> → S = User (Source)
 *   - Result<User>                → T = User (성공 데이터)
 *   - ApiResponse<User>           → T = User (응답 데이터)
 *
 * ID 타입이 Long인 이유:
 *   Product는 ID 타입이 String(code).
 *   두 도메인을 비교하면 Generic이 왜 <T, ID> 두 개의 타입 파라미터를 받는지 이해가 됨
 */
public class User {

    private final Long id;
    private final String name;
    private final String email;

    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
