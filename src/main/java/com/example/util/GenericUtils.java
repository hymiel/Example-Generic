package com.example.util;

import java.util.List;
import java.util.Optional;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 4] Generic 메서드 — GenericUtils
 * ════════════════════════════════════════════════════════
 *
 * 클래스 자체는 Generic이 아니지만, 특정 메서드만 Generic인 예제
 *
 * ── Generic 클래스 vs Generic 메서드 ────────────────────
 *
 *   [Generic 클래스]
 *   public class ApiResponse<T> { ... }
 *     → 인스턴스를 만들 때 T가 결정
 *     → 모든 메서드에서 T를 공유
 *
 *   [Generic 메서드]
 *   public static <T> T getFirst(List<T> list) { ... }
 *     → 메서드 호출할 때마다 T가 독립적으로 결정
 *     → 클래스가 Generic이 아니어도 됨
 *
 *   언제 Generic 메서드를 쓰나?
 *     - 유틸리티 클래스처럼 인스턴스 없이 static으로 쓸 때
 *     - 메서드마다 독립적인 타입이 필요할 때
 *     - 클래스 전체를 Generic으로 만들 필요가 없을 때
 */
public final class GenericUtils {

    // 유틸리티 클래스는 인스턴스 생성을 막음
    private GenericUtils() {
    }

    /**
     * 리스트의 첫 번째 원소를 반환
     *
     * ── 타입 추론 과정 ────────────────────────────────────
     *
     *   String first = GenericUtils.getFirst(List.of("A", "B"));
     *                                                ^^^^^^^^^^
     *                              List<String>이므로 T = String 추론
     *                  ^^^^^^
     *                  반환 타입이 String이므로 T = String 확정
     *
     *   Integer first = GenericUtils.getFirst(List.of(1, 2, 3));
     *                               → T = Integer 추론
     *
     * ── Optional 버전도 제공 ──────────────────────────────
     *
     *   null 반환 대신 Optional로 감싸면 더 안전
     *   getFirstOpt()를 참고
     *
     * @return 첫 번째 원소, 없으면 null
     */
    public static <T> T getFirst(List<T> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /**
     * 리스트의 첫 번째 원소를 Optional로 반환
     *
     * null 반환이 불안하다면 이 버전을 사용
     *
     * 예:
     *   GenericUtils.getFirstOpt(List.of("A", "B"))
     *     → Optional.of("A")
     *
     *   GenericUtils.getFirstOpt(List.of())
     *     → Optional.empty()
     */
    public static <T> Optional<T> getFirstOpt(List<T> list) {
        if (list == null || list.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(list.get(0));
    }
}
