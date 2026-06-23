package cmmg.test_spring_batch.processors;

import org.springframework.batch.infrastructure.item.ItemProcessor;

public class SimpleItemProcessor implements ItemProcessor<String, String> {
    
    @Override
    public String process(String item) {
        return item.toUpperCase();
    }
}
