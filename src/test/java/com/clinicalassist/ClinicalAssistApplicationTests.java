package com.clinicalassist;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(locations = "classpath:application.yml")
class ClinicalAssistApplicationTests {

    @Test
    void contextLoads() {
        // Test that the Spring context loads successfully
    }
}
