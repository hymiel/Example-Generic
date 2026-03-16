package com.example.response;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 1-C] Generic 래퍼 클래스 — Result<T>
 * ════════════════════════════════════════════════════════
 *
 * 성공/실패를 예외(Exception) 대신 객체로 표현하는 패턴
 *
 * ── ApiResponse<T>와의 차이 ────────────────────────────
 *
 *   ApiResponse<T>  : HTTP 응답 레이어 (Controller → Client)
 *   Result<T>       : 서비스 레이어 내부 (Service → Controller)
 *
 *   Result는 예외를 던지지 않고 성공/실패 여부를 타입 안전하게 반환할 때 사용
 *
 * ── Optional<T>과의 차이 ────────────────────────────────
 *
 *   Optional<T>   : 값이 있거나(present) 없거나(empty) → 2가지 상태
 *   Result<T>     : 성공(ok) 또는 실패(fail, 메시지 포함) → 2가지 상태 + 실패 원인
 *
 *   실패 원인을 함께 전달해야 할 때 Result<T>가 Optional보다 나음
 *
 * ── 실제 흐름 ───────────────────────────────────────────
 *
 *   UserService.findUser(id)
 *     ├── 사용자 있음 → Result.ok(user)      → success=true,  data=user
 *     └── 사용자 없음 → Result.fail("없음")  → success=false, errorMessage="없음"
 *
 *   호출자는 isSuccess()로 분기 후 getData() 또는 getErrorMessage() 사용
 *
 * ── 실무 유사 패턴 ──────────────────────────────────────
 *
 *   Kotlin: Result<T>, Either<Error, T>
 *   Rust:   Result<T, E>
 *   Java:   직접 구현하거나 Vavr 라이브러리의 Either<L, R> 사용
 *
 * ── 생성자가 private인 이유 ─────────────────────────────
 *
 *   ok()와 fail()이라는 의도가 명확한 이름으로만 생성하도록 강제
 *   new Result(true, ..., null) 처럼 모호한 생성을 막음
 */
public class Result<T> {

    private final boolean success;
    private final T data;
    private final String errorMessage;

    // private: 외부에서 직접 생성 불가 → ok() / fail() 만 허용
    private Result(boolean success, T data, String errorMessage) {
        this.success = success;
        this.data = data;
        this.errorMessage = errorMessage;
    }

    /**
     * 성공 결과 생성
     *
     * Result<User> r = Result.ok(user);
     * → success=true, data=user, errorMessage=null
     */
    public static <T> Result<T> ok(T data) {
        return new Result<>(true, data, null);
    }

    /**
     * 실패 결과 생성
     *
     * Result<User> r = Result.fail("사용자 없음");
     * → success=false, data=null, errorMessage="사용자 없음"
     */
    public static <T> Result<T> fail(String errorMessage) {
        return new Result<>(false, null, errorMessage);
    }

    public boolean isSuccess() {
        return success;
    }

    public T getData() {
        return data;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    @Override
    public String toString() {
        return "Result{" +
                "success=" + success +
                ", data=" + data +
                ", errorMessage='" + errorMessage + '\'' +
                '}';
    }
}
