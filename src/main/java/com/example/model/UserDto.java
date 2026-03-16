package com.example.model;

/**
 * ════════════════════════════════════════════════════════
 * [모델] UserDto  (Data Transfer Object)
 * ════════════════════════════════════════════════════════
 *
 * GenericMapper<User, UserDto> 예제에서 변환 대상(Target)으로 사용
 *
 * User vs UserDto 비교:
 *
 *   User    : id, name, email  (DB에서 오는 전체 데이터)
 *   UserDto : id, name         (외부에 노출할 일부 데이터)
 *
 * Generic Mapper 관점:
 *   GenericMapper<S, T> 에서
 *     S = User    (Source, 변환 전)
 *     T = UserDto (Target, 변환 후)
 *
 * 이 변환 관계를 Generic으로 표현하면 다른 도메인(예: Product → ProductDto)도 동일한 Mapper 인터페이스로 처리
 */
public class UserDto {

    private final Long id;
    private final String name;

    public UserDto(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
