package com.example.util;

import java.util.List;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 5-A] 와일드카드 — <? extends Number>  (상한 와일드카드)
 * ════════════════════════════════════════════════════════
 *
 * "Number의 하위 타입이면 뭐든 받을 수 있다"는 의미
 *
 * ── 왜 <T extends Number>가 아니라 <? extends Number>인가? ──
 *
 *   두 표현 모두 Number 하위 타입만 허용하지만, 의미가 다름
 *
 *   <T extends Number>: 타입 파라미터 T를 이름으로 쓸 수 있음
 *     → T를 반환하거나 다른 곳에도 써야 할 때 사용
 *     → 예: public static <T extends Number> T max(List<T> list)
 *
 *   <? extends Number>: 타입 이름이 필요 없을 때
 *     → 그냥 읽어서 Number로 다루기만 하면 충분할 때
 *     → 코드가 더 간결해짐
 *
 * ── PECS 원칙: Producer Extends ─────────────────────────
 *
 *   extends 와일드카드 → 컬렉션에서 "꺼내기(읽기, read)"만 가능
 *
 *   List<? extends Number> numbers = ...
 *     numbers.get(0)  → OK  (Number로 꺼낼 수 있음)
 *     numbers.add(1)  → 컴파일 에러! (뭘 넣어야 할지 모름)
 *
 *   왜 add가 안 되나?
 *     List<Integer>가 들어올 수도 있고, List<Double>이 들어올 수도 있음
 *     컴파일러는 실제 타입을 모르므로 안전하게 add를 막음
 *
 * ── 동작 흐름 ───────────────────────────────────────────
 *
 *   sum(List.of(1, 2, 3))        → List<Integer>, Integer extends Number ✓
 *   sum(List.of(1.5, 2.5, 3.5)) → List<Double>,  Double  extends Number ✓
 *   sum(List.of(1L, 2L, 3L))    → List<Long>,    Long    extends Number ✓
 *
 *   내부에서는 Number로 다루므로 doubleValue() 호출 가능
 */
public final class NumberCalculator {

    private NumberCalculator() {
    }

    /**
     * Number의 하위 타입 리스트를 모두 더해 double로 반환
     *
     * <? extends Number>: Integer, Double, Long 등 Number 하위 타입의 List 모두 허용
     *
     * 내부적으로는 Number 타입으로 다루므로 number.doubleValue()로 어떤 숫자 타입이든 처리 가능
     */
    public static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number number : numbers) {
            // Number 인터페이스의 doubleValue()로 통일해서 합산
            total += number.doubleValue();
        }
        return total;
    }
}
