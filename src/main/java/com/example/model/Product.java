package com.example.model;

/**
 * ════════════════════════════════════════════════════════
 * [모델] Product
 * ════════════════════════════════════════════════════════
 *
 * User와 의도적으로 다른 구조를 가진 두 번째 도메인 모델
 *
 * User와 다른 점:
 *   - ID 타입이 Long이 아니라 String (code 필드 사용)
 *
 * 이 차이가 Generic에서 왜 중요한가:
 *
 *   BaseRepository<User,    Long>    ← ID = Long
 *   BaseRepository<Product, String>  ← ID = String
 *
 *   같은 인터페이스(BaseRepository)를 두 가지 타입 조합으로 재사용할 수 있다는 것을 보여줌
 *   Generic이 없다면 UserRepository, ProductRepository를 각각 다르게 만들어야 함
 */
public class Product {

    private final String code;
    private final String name;
    private final int price;

    public Product(String code, String name, int price) {
        this.code = code;
        this.name = name;
        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
