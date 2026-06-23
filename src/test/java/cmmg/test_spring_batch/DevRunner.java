package cmmg.test_spring_batch;

import org.springframework.boot.builder.SpringApplicationBuilder;

public class DevRunner {
    
    public static void main(String[] args) {
        new SpringApplicationBuilder(TestSpringBatchApplication.class)
            .profiles("dev")
            .run();
    }
}
