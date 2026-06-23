package cmmg.test_spring_batch.writers;

import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;


public class SimpleItemWriter implements ItemWriter<String> {
    
    @Override
    public void write(Chunk<? extends String> items) {
        items.forEach(System.out::println);
    }
}
