package com.example.service;

import com.example.response.Result;

import java.util.List;

/**
 * ════════════════════════════════════════════════════════
 * [패턴 8] Generic Service 인터페이스 — BaseService<T, ID>
 * ════════════════════════════════════════════════════════
 *
 * BaseRepository<T, ID>와 같은 구조로 서비스 레이어에도 Generic 계약을 정의
 *
 * ── BaseRepository<T, ID>와 비교 ─────────────────────────
 *
 *   BaseRepository<T, ID>  → 데이터 저장소 계약 (인프라 레이어)
 *   BaseService<T, ID>     → 비즈니스 로직 계약 (서비스 레이어)
 *
 *   서비스는 Repository를 감싸고, 추가 비즈니스 규칙을 적용
 *   반환 타입으로 Result<T>를 사용해 예외 없이 성공/실패를 표현
 *
 * ── Result<T>를 반환하는 이유 ───────────────────────────
 *
 *   일반적인 방법: 실패 시 예외를 던짐
 *     User find(Long id) throws UserNotFoundException
 *
 *   Result<T> 방법: 성공/실패를 객체로 반환
 *     Result<User> find(Long id)
 *
 *   Result 방법의 장점:
 *     - 호출자가 try/catch 없이 isSuccess()로 분기
 *     - 반환 타입만 봐도 실패 가능성이 명확
 *
 * ── Result<Void> 의미 ────────────────────────────────────
 *
 *   delete는 반환할 데이터가 없음
 *   Result<Void>: 성공/실패만 알리고 데이터는 없음
 *   → Result.ok(null) 로 표현
 */
public interface BaseService<T, ID> {

    /** 엔티티를 저장하고 결과를 반환. */
    Result<T> create(T entity);

    /** ID로 엔티티를 조회, 없으면 Result.fail() 반환. */
    Result<T> findById(ID id);

    /** 모든 엔티티를 조회 */
    Result<List<T>> findAll();

    /** ID에 해당하는 엔티티를 삭제 */
    Result<Void> delete(ID id);
}
