package com.example.mapper;

import java.util.List;
import java.util.stream.Collectors;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 3] Generic 함수형 인터페이스 — GenericMapper<S, T>
 * ════════════════════════════════════════════════════════
 *
 * 두 타입 간의 변환(매핑) 로직을 Generic으로 추상화
 *
 * ── 타입 파라미터 ────────────────────────────────────────
 *
 *   S = Source (변환 전 타입)
 *   T = Target (변환 후 타입)
 *
 *   사용 예:
 *     GenericMapper<User, UserDto>         → 엔티티 → DTO
 *     GenericMapper<Product, ProductResponse> → 엔티티 → 응답 객체
 *     GenericMapper<String, Integer>       → 문자열 → 숫자
 *
 * ── @FunctionalInterface 란? ─────────────────────────────
 *
 *   추상 메서드가 정확히 하나뿐인 인터페이스를 함수형 인터페이스
 *   @FunctionalInterface 어노테이션은 이를 컴파일러가 검증
 *
 *   덕분에 람다식으로 간결하게 구현
 *
 *   // 일반적인 익명 클래스 구현
 *   GenericMapper<User, UserDto> mapper = new GenericMapper<>() {
 *       @Override
 *       public UserDto map(User source) {
 *           return new UserDto(source.getId(), source.getName());
 *       }
 *   };
 *
 *   // 람다로 표현 (훨씬 간결)
 *   GenericMapper<User, UserDto> mapper =
 *       source -> new UserDto(source.getId(), source.getName());
 *
 * ── default 메서드로 공통 로직 재사용 ──────────────────
 *
 *   구현체는 map(S source) 하나만 구현
 *   mapAll()은 default 메서드로 기본 구현이 제공되므로 따로 구현하지 않아도 목록 변환이 가능
 *
 *   흐름:
 *     mapAll(List<User>)
 *       └─ 각 User에 대해 map(user) 호출 (구현체 메서드)
 *            └─ new UserDto(user.getId(), user.getName())
 *
 * ── 실무 유사 패턴 ──────────────────────────────────────
 *
 *   Java 표준 라이브러리의 Function<T, R> 과 구조가 동일
 *   (Function.apply() = GenericMapper.map())
 *   실무에서는 ModelMapper, MapStruct 같은 라이브러리가 이 역할 수행
 */
@FunctionalInterface
public interface GenericMapper<S, T> {

    /**
     * 단건 변환 (구현 필수)
     *
     * S(Source)를 받아서 T(Target)으로 변환
     * 람다 구현 예: source -> new UserDto(source.getId(), source.getName())
     */
    T map(S source);

    /**
     * 목록 변환 (default 구현 제공 — 별도 구현 불필요)
     *
     * map()을 반복 호출하여 List<S>를 List<T>로 변환
     *
     * 호출 흐름:
     *   mapAll([user1, user2])
     *     → map(user1) → UserDto{1, "Alice"}
     *     → map(user2) → UserDto{2, "Bob"}
     *     → [UserDto{1, "Alice"}, UserDto{2, "Bob"}]
     */
    default List<T> mapAll(List<S> sourceList) {
        return sourceList.stream()
                .map(this::map)
                .collect(Collectors.toList());
    }
}
