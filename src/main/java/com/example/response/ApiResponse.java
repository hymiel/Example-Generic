package com.example.response;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 1] Generic 래퍼 클래스 — ApiResponse<T>
 * ════════════════════════════════════════════════════════
 *
 * 가장 대표적인 실무 Generic 패턴
 *
 * ── 왜 Generic이 필요한가? ──────────────────────────────
 *
 *   API 응답 포맷은 항상 동일
 *     { "success": true, "data": ..., "message": "..." }
 *
 *   하지만 data 안의 타입은 API마다 다름
 *     /api/users/1    → data: User
 *     /api/users      → data: List<User>
 *     /api/products/1 → data: Product
 *
 *   Generic이 없으면:
 *     UserApiResponse, ListUserApiResponse, ProductApiResponse ...
 *     → 중복 클래스가 무한정 늘어나게 됨
 *
 *   Generic을 쓰면:
 *     ApiResponse<User>
 *     ApiResponse<List<User>>
 *     ApiResponse<Product>
 *     → 클래스 하나로 모두 표현 가능
 *
 * ── 클래스 Generic vs 메서드 Generic ───────────────────
 *
 *   클래스 선언: public class ApiResponse<T>
 *     → 인스턴스를 만들 때 T가 결정
 *     → ApiResponse<User> resp = ...  여기서 T = User 고정
 *
 *   메서드 선언: public static <T> ApiResponse<T> success(...)
 *     → 메서드 앞의 <T>는 "이 메서드 자체가 Generic"이라는 의미 → 호출할 때 T가 결정
 *     → ApiResponse.success(user, "...")  여기서 T = User 추론
 *
 *   static 메서드는 인스턴스 없이 호출되므로 클래스의 <T>를 쓸 수 없어 메서드에 별도로 <T>를 선언
 */
public class ApiResponse<T> {

    private final boolean success;
    private final T data;
    private final String message;

    // private 생성자 → 외부에서 직접 new 불가
    // 반드시 success() 또는 fail() 정적 팩토리 메서드를 통해서만 생성
    private ApiResponse(boolean success, T data, String message) {
        this.success = success;
        this.data = data;
        this.message = message;
    }

    /**
     * 성공 응답 생성
     *
     * 메서드 앞 <T>: 이 메서드가 Generic임을 선언
     * 반환 타입 ApiResponse<T>: 인자로 받은 data의 타입이 T로 결정됨
     *
     * 호출 예:
     *   ApiResponse<User> r = ApiResponse.success(user, "조회 성공");
     *   // → T = User 로 컴파일러가 추론
     */
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(true, data, message);
    }

    /**
     * 실패 응답 생성
     *
     * 실패 시 data는 없으므로 null을 넣고 T는 호출하는 쪽의 맥락으로 결정
     *
     * 호출 예:
     *   ApiResponse<User> r = ApiResponse.fail("사용자 없음");
     *   // → T = User (대입 변수 타입으로 추론)
     */
    public static <T> ApiResponse<T> fail(String message) {
        return new ApiResponse<>(false, null, message);
    }

    public boolean isSuccess() {
        return success;
    }

    // 반환 타입이 T → 꺼낼 때 캐스팅 불필요
    public T getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "ApiResponse{" +
                "success=" + success +
                ", data=" + data +
                ", message='" + message + '\'' +
                '}';
    }
}
