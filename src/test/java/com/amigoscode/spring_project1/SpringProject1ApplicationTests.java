package com.amigoscode.spring_project1;

import com.amigoscode.spring_project1.config.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@Import(TestcontainersConfiguration.class)
class SpringProject1ApplicationTests {


    @Test
    void contextLoads() {
    }

}
