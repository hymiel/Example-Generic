package com.example.response;

import java.util.List;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 1-B] Generic 래퍼 클래스 — PageResponse<T>
 * ════════════════════════════════════════════════════════
 *
 * 페이징 응답을 표현하는 Generic 클래스
 *
 * ── ApiResponse<T>와의 차이 ────────────────────────────
 *
 *   ApiResponse<T>   : 단건 또는 임의의 데이터를 감싸는 범용 래퍼
 *   PageResponse<T>  : 목록 + 페이징 정보를 함께 담는 전용 래퍼
 *
 *   실제 API 응답에서는 다음과 같이 조합하여 사용함
 *
 *   ApiResponse<PageResponse<User>>
 *     → 바깥: 성공/실패 + 메시지
 *     → 안쪽: 목록 데이터 + 페이징 정보
 *
 * ── List<T>를 필드로 가지는 Generic ────────────────────
 *
 *   content 필드의 타입: List<T>
 *   T가 결정되면 content의 원소 타입도 자동으로 결정
 *
 *   PageResponse<User>    → content: List<User>
 *   PageResponse<Product> → content: List<Product>
 *
 * ── 실무 활용 ───────────────────────────────────────────
 *
 *   Spring Data JPA의 Page<T>와 동일한 구조
 *   프레임워크 없이 직접 구현하면 이런 형태가 됨
 */
public class PageResponse<T> {

    private final List<T> content;     // 현재 페이지의 데이터 목록
    private final int page;            // 현재 페이지 번호 (0-based)
    private final int size;            // 페이지 크기 (한 페이지당 항목 수)
    private final long totalElements;  // 전체 데이터 수

    public PageResponse(List<T> content, int page, int size, long totalElements) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
    }

    /**
     * 전체 페이지 수를 계산
     * 이 메서드는 T와 무관하게 숫자 연산이므로 Generic이 필요 없음
     */
    public int getTotalPages() {
        return (int) Math.ceil((double) totalElements / size);
    }

    public List<T> getContent() {
        return content;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

    public long getTotalElements() {
        return totalElements;
    }

    @Override
    public String toString() {
        return "PageResponse{" +
                "content=" + content +
                ", page=" + page +
                ", size=" + size +
                ", totalElements=" + totalElements +
                ", totalPages=" + getTotalPages() +
                '}';
    }
}
