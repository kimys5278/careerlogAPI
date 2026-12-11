package com.careerlog;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

/**
 * Docker 가 실행 중이어야 한다 (Testcontainers 가 MariaDB 컨테이너를 띄움).
 */
@SpringBootTest
@Import(TestcontainersConfig.class)
class CareerlogApplicationTests {

    @Test
    void contextLoads() {
    }
}
