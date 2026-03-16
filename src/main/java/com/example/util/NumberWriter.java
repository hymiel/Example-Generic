package com.example.util;

import java.util.List;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 5-B] 와일드카드 — <? super Integer>  (하한 와일드카드)
 * ════════════════════════════════════════════════════════
 *
 * "Integer를 담을 수 있는 상위 타입 컬렉션이면 뭐든 받을 수 있다"는 의미
 *
 * ── 어떤 List가 허용되나? ────────────────────────────────
 *
 *   Integer의 상위 타입: Integer → Number → Object
 *
 *   List<Integer> target → 허용 (Integer super Integer ✓)
 *   List<Number>  target → 허용 (Number  super Integer ✓)
 *   List<Object>  target → 허용 (Object  super Integer ✓)
 *   List<Double>  target → 불허 (Double  super Integer ✗, 형제 관계)
 *
 * ── PECS 원칙: Consumer Super ───────────────────────────
 *
 *   super 와일드카드 → 컬렉션에 "넣기(쓰기, write)"만 안전
 *
 *   List<? super Integer> target = ...
 *     target.add(42)     → OK  (Integer 넣기 가능)
 *     Integer x = target.get(0) → 컴파일 에러!
 *                                 꺼낼 때 타입을 보장 못함
 *                                 (Object로만 꺼낼 수 있음)
 *
 *   왜 꺼내기가 안 되나?
 *     target이 List<Number>일 수도 있어서 꺼낸 값이 Integer인지 보장할 수 없음
 *
 * ── extends vs super 정리 ────────────────────────────────
 *
 *   와일드카드       │ 읽기(get) │ 쓰기(add) │ 대표 용도
 *   ─────────────────┼───────────┼───────────┼──────────────
 *   <? extends T>   │    ✓      │    ✗      │ 읽기 전용 API
 *   <? super T>     │    ✗*     │    ✓      │ 쓰기 전용 API
 *   <T>             │    ✓      │    ✓      │ 읽기/쓰기 모두
 *
 *   * Object로는 꺼낼 수 있지만 타입 정보가 없음
 *
 * ── 실무 활용 ───────────────────────────────────────────
 *
 *   Java Collections.sort()도 이 패턴을 사용
 *   sort(List<T> list, Comparator<? super T> c)
 *   → T의 상위 타입 Comparator도 허용하여 재사용성을 높임
 */
public final class NumberWriter {

    private NumberWriter() {
    }

    /**
     * Integer 값들을 target 컬렉션에 추가
     *
     * target 타입: List<? super Integer>
     *   → List<Integer>, List<Number>, List<Object> 모두 가능
     *   → addAll()로 Integer를 넣을 수 있음이 보장됨
     *
     * 활용 예:
     *   List<Number>  numbers = new ArrayList<>();
     *   List<Object>  objects = new ArrayList<>();
     *
     *   addIntegers(numbers, List.of(1, 2, 3));  // OK
     *   addIntegers(objects, List.of(1, 2, 3));  // OK
     */
    public static void addIntegers(List<? super Integer> target, List<Integer> values) {
        target.addAll(values);
    }
}
