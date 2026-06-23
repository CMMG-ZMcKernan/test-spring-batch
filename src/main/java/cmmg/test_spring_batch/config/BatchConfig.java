package cmmg.test_spring_batch.config;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cmmg.test_spring_batch.listeners.JobCompletedNotificationListener;
import cmmg.test_spring_batch.processors.SimpleItemProcessor;
import cmmg.test_spring_batch.readers.SimpleItemReader;
import cmmg.test_spring_batch.writers.SimpleItemWriter;

@Configuration
@EnableBatchProcessing
public class BatchConfig {
    
    @Bean
    public Job job(JobRepository jobRepository, Step testStep, JobCompletedNotificationListener jobCompletedNotificationListener) { 
        return new JobBuilder("testJob", jobRepository)
            .listener(jobCompletedNotificationListener)
            .start(testStep)
            .build();
    }

    @Bean
    public Step testStep(JobRepository jobRepository) {
        return new StepBuilder("testStep", jobRepository)
            .<String, String>chunk(10)
            .reader(reader())
            .processor(processor())
            .writer(writer())
            .faultTolerant()
            .retry(Exception.class)
            .retryLimit(3)
            .skip(NullPointerException.class)
            .skipLimit(5)
            .build();
    }

    @Bean
    public ItemReader<String> reader() {
        return new SimpleItemReader();
    }

    @Bean
    public ItemProcessor<String, String> processor() {
        return new SimpleItemProcessor();
    }

    @Bean
    public ItemWriter<String> writer() {
        return new SimpleItemWriter();
    }

}
