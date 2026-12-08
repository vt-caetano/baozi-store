package br.com.baozistore;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:testdb")
class BaoziStoreApplicationTests {

    @Test
    void contextLoads() {
    }
}
