package com.example.app;

import com.example.event.AccountCreatedEvent;
import com.example.event.AccountCreatedHandler;
import com.example.event.EventPublisher;
import com.example.event.SimpleEventPublisher;
import com.example.factory.GenericFactory;
import com.example.factory.UserFactory;
import com.example.mapper.GenericMapper;
import com.example.model.AdminUser;
import com.example.model.Product;
import com.example.model.User;
import com.example.model.UserDto;
import com.example.repository.BaseRepository;
import com.example.repository.InMemoryRepository;
import com.example.response.ApiResponse;
import com.example.response.PageResponse;
import com.example.response.Result;
import com.example.service.GenericCrudService;
import com.example.service.UserService;
import com.example.util.GenericUtils;
import com.example.util.NumberCalculator;
import com.example.util.NumberWriter;

import java.util.ArrayList;
import java.util.List;

/**
 * ════════════════════════════════════════════════════════
 * ExampleGenericApp — 실행 진입점
 * ════════════════════════════════════════════════════════
 *
 * Java Generic의 실무 패턴 예제
 *
 * ── 실행 순서 (패턴별) ───────────────────────────────────
 *
 *    1.  ApiResponse<T>              Generic 래퍼 클래스
 *    2.  PageResponse<T>             Generic 래퍼 클래스 (페이징)
 *    3.  BaseRepository / InMemoryRepository  Generic 인터페이스 + 구현체
 *    4.  GenericMapper<S, T>         Generic 함수형 인터페이스
 *    5.  GenericUtils.getFirst()     Generic 메서드
 *    6.  NumberCalculator            <? extends Number> 와일드카드
 *    7.  NumberWriter                <? super Integer> 와일드카드
 *    8.  EventPublisher<T>           Generic 이벤트 발행
 *    9.  Result<T> + UserService     Generic 결과 + 도메인 서비스
 *   10.  AdminUser                   Generic과 상속 계층
 *   11.  GenericCrudService<T, ID>   Generic 범용 CRUD 서비스
 *   12.  GenericFactory<T>           Generic 팩토리
 *   13.  EventHandler<T>             Generic 이벤트 핸들러
 *
 * ── 핵심 Generic 문법 정리 ──────────────────────────────
 *
 *   <T>              타입 파라미터 (하나의 임의 타입)
 *   <T, ID>          타입 파라미터 두 개
 *   <T extends X>    T는 X의 하위 타입이어야 함 (상한 경계)
 *   <? extends X>    읽기 전용 와일드카드 (Producer)
 *   <? super X>      쓰기 전용 와일드카드 (Consumer)
 */
public class ExampleGenericApp {

    public static void main(String[] args) {

        // ─────────────────────────────────────────────────────
        // 1. ApiResponse<T>
        //    패턴: Generic 래퍼 클래스
        //    포인트: 클래스 Generic + static Generic 메서드
        // ─────────────────────────────────────────────────────
        printTitle("1. ApiResponse<T> — Generic 래퍼 클래스");

        User user = new User(1L, "Alice", "alice@example.com");

        // ApiResponse<User>: T = User
        ApiResponse<User> userResponse = ApiResponse.success(user, "사용자 조회 성공");
        System.out.println(userResponse);

        // ApiResponse<List<User>>: T = List<User>  ← Generic 중첩
        List<User> users = List.of(
                new User(1L, "Alice", "alice@example.com"),
                new User(2L, "Bob", "bob@example.com")
        );
        ApiResponse<List<User>> userListResponse = ApiResponse.success(users, "사용자 목록 조회 성공");
        System.out.println(userListResponse);

        // ─────────────────────────────────────────────────────
        // 2. PageResponse<T>
        //    패턴: Generic 래퍼 클래스 (페이징 특화)
        //    포인트: List<T>를 필드로 가지는 Generic 클래스
        // ─────────────────────────────────────────────────────
        printTitle("2. PageResponse<T> — 페이징 래퍼");

        // PageResponse<User>: content = List<User>
        PageResponse<User> pageResponse = new PageResponse<>(users, 0, 10, 2);
        System.out.println(pageResponse);

        // ─────────────────────────────────────────────────────
        // 3. BaseRepository<T, ID> + InMemoryRepository<T, ID>
        //    패턴: Generic 인터페이스 + Generic 구현체
        //    포인트: 타입 파라미터 두 개(T=엔티티, ID=식별자)
        //           Function<T, ID>로 ID 추출 전략 주입
        // ─────────────────────────────────────────────────────
        printTitle("3. BaseRepository<T, ID> / InMemoryRepository<T, ID>");

        // 같은 인터페이스를 두 가지 타입 조합으로 재사용
        // ① T=User,    ID=Long
        // ② T=Product, ID=String
        BaseRepository<User, Long> userRepository =
                new InMemoryRepository<>(User::getId);       // extractId = user -> user.getId()

        BaseRepository<Product, String> productRepository =
                new InMemoryRepository<>(Product::getCode);  // extractId = product -> product.getCode()

        userRepository.save(new User(1L, "Alice", "alice@example.com"));
        userRepository.save(new User(2L, "Bob", "bob@example.com"));

        productRepository.save(new Product("P-100", "Keyboard", 89000));
        productRepository.save(new Product("P-200", "Mouse", 35000));

        System.out.println("find user by id=1: " + userRepository.findById(1L).orElseThrow());
        System.out.println("find all products: " + productRepository.findAll());

        // ─────────────────────────────────────────────────────
        // 4. GenericMapper<S, T>
        //    패턴: Generic 함수형 인터페이스
        //    포인트: @FunctionalInterface + 람다 구현 + default 메서드
        // ─────────────────────────────────────────────────────
        printTitle("4. GenericMapper<S, T> — 함수형 인터페이스");

        // S=User, T=UserDto
        // 람다로 map() 구현: source -> new UserDto(...)
        GenericMapper<User, UserDto> userMapper =
                source -> new UserDto(source.getId(), source.getName());

        UserDto dto = userMapper.map(user);           // 단건 변환
        System.out.println("단건: " + dto);

        List<UserDto> userDtos = userMapper.mapAll(users);  // 목록 변환 (default 메서드)
        System.out.println("목록: " + userDtos);

        // ─────────────────────────────────────────────────────
        // 5. GenericUtils.getFirst()
        //    패턴: Generic 메서드 (클래스는 Generic 아님)
        //    포인트: 호출 시점에 T가 결정됨
        // ─────────────────────────────────────────────────────
        printTitle("5. GenericUtils.getFirst() — Generic 메서드");

        // 같은 메서드를 String, Integer에 모두 사용
        String firstString = GenericUtils.getFirst(List.of("A", "B", "C"));  // T=String
        Integer firstInteger = GenericUtils.getFirst(List.of(10, 20, 30));    // T=Integer

        System.out.println("firstString  = " + firstString);
        System.out.println("firstInteger = " + firstInteger);

        // ─────────────────────────────────────────────────────
        // 6. NumberCalculator — <? extends Number>
        //    패턴: 상한 와일드카드 (Upper Bounded Wildcard)
        //    포인트: 읽기(read) 전용 — Number로 꺼낼 수 있음
        // ─────────────────────────────────────────────────────
        printTitle("6. <? extends Number> — 상한 와일드카드 (읽기)");

        // List<Integer>, List<Double> 모두 <? extends Number>에 해당
        List<Integer> integers = List.of(1, 2, 3);
        List<Double> doubles = List.of(1.5, 2.5, 3.5);

        System.out.println("sum(integers) = " + NumberCalculator.sum(integers));  // 6.0
        System.out.println("sum(doubles)  = " + NumberCalculator.sum(doubles));   // 7.5

        // ─────────────────────────────────────────────────────
        // 7. NumberWriter — <? super Integer>
        //    패턴: 하한 와일드카드 (Lower Bounded Wildcard)
        //    포인트: 쓰기(write) 전용 — Integer를 넣을 수 있음
        // ─────────────────────────────────────────────────────
        printTitle("7. <? super Integer> — 하한 와일드카드 (쓰기)");

        // List<Number>는 List<? super Integer> 에 해당
        // (Number는 Integer의 상위 타입이므로 Integer를 담을 수 있음)
        List<Number> targetNumbers = new ArrayList<>();
        NumberWriter.addIntegers(targetNumbers, List.of(100, 200, 300));
        System.out.println("targetNumbers = " + targetNumbers);

        // ─────────────────────────────────────────────────────
        // 8. EventPublisher<T>
        //    패턴: Generic 인터페이스 + 구현체 교체 가능 구조
        //    포인트: T로 이벤트 타입 고정, 구현체는 SimpleEventPublisher
        // ─────────────────────────────────────────────────────
        printTitle("8. EventPublisher<T> — Generic 이벤트 발행");

        // EventPublisher<AccountCreatedEvent>: T = AccountCreatedEvent
        EventPublisher<AccountCreatedEvent> eventPublisher = new SimpleEventPublisher<>();
        eventPublisher.publish(new AccountCreatedEvent(1001L, "alice@example.com"));

        // ─────────────────────────────────────────────────────
        // 9. Result<T> + UserService
        //    패턴: Generic 결과 래퍼 + 도메인 서비스
        //    포인트: Optional → Result 변환 패턴
        // ─────────────────────────────────────────────────────
        printTitle("9. Result<T> + UserService — 성공/실패를 객체로");

        UserService userService = new UserService(userRepository);

        Result<User> found = userService.findUser(1L);     // 성공
        Result<User> notFound = userService.findUser(999L); // 실패

        System.out.println("found    = " + found);
        System.out.println("notFound = " + notFound);

        // ─────────────────────────────────────────────────────
        // 10. AdminUser — 상속 계층과 Generic
        //     포인트: 하위 타입이 상위 타입 Generic에 들어가는 경우
        // ─────────────────────────────────────────────────────
        printTitle("10. AdminUser — 상속과 Generic 계층");

        AdminUser adminUser = new AdminUser(10L, "Manager", "manager@example.com", "SUPER_ADMIN");
        System.out.println(adminUser);

        // AdminUser는 User의 하위 타입이므로
        // BaseRepository<User, Long>에 save 가능
        userRepository.save(adminUser);
        System.out.println("adminUser saved: " + userRepository.findById(10L).orElseThrow());

        // ─────────────────────────────────────────────────────
        // 11. GenericCrudService<T, ID>
        //     패턴: Generic Service — 범용 CRUD
        //     포인트: Repository를 Generic으로 주입받아 어떤 도메인에도 재사용
        // ─────────────────────────────────────────────────────
        printTitle("11. GenericCrudService<T, ID> — 범용 CRUD 서비스");

        // UserService와 달리 GenericCrudService는
        // Repository만 넘기면 구현 없이 CRUD 서비스가 완성됩니다.
        GenericCrudService<User, Long> crudService =
                new GenericCrudService<>(userRepository);

        Result<User> createResult = crudService.create(new User(99L, "Charlie", "charlie@example.com"));
        System.out.println("create: " + createResult);

        Result<User> findResult = crudService.findById(99L);
        System.out.println("find:   " + findResult);

        Result<List<User>> allResult = crudService.findAll();
        System.out.println("findAll count: " + allResult.getData().size() + "명");

        Result<Void> deleteResult = crudService.delete(99L);
        System.out.println("delete: " + deleteResult);

        // ─────────────────────────────────────────────────────
        // 12. GenericFactory<T>
        //     패턴: Generic 팩토리
        //     포인트: 객체 생성 전략을 Generic으로 분리
        // ─────────────────────────────────────────────────────
        printTitle("12. GenericFactory<T> — Generic 팩토리");

        GenericFactory<User> userFactory = new UserFactory();
        User newUser = userFactory.create();
        System.out.println("created: " + newUser);

        // 람다로도 구현 가능 (Supplier<T>와 동일한 구조)
        GenericFactory<Product> productFactory =
                () -> new Product("P-999", "Sample", 0);
        System.out.println("created: " + productFactory.create());

        // ─────────────────────────────────────────────────────
        // 13. EventHandler<T>
        //     패턴: Generic 이벤트 핸들러
        //     포인트: Publisher가 발행한 이벤트를 Handler가 수신
        // ─────────────────────────────────────────────────────
        printTitle("13. EventHandler<T> — Generic 이벤트 처리");

        // 이벤트 생성
        AccountCreatedEvent event = new AccountCreatedEvent(2001L, "bob@example.com");

        // 핸들러 생성 (EventHandler<AccountCreatedEvent> 구현체)
        AccountCreatedHandler handler = new AccountCreatedHandler();

        // 핸들러로 직접 처리 (실무에서는 Publisher → 이벤트 버스 → Handler 순서)
        handler.handle(event);
    }

    /**
     * 콘솔 출력 구분선
     */
    private static void printTitle(String title) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println("  " + title);
        System.out.println("==================================================");
    }
}
