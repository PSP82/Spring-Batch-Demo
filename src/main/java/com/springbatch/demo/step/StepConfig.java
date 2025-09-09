package com.springbatch.demo.step;

import com.springbatch.demo.listener.CustomSkipListener;
import com.springbatch.demo.processor.TextItemProcessor;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class StepConfig {
    @Bean
    protected Step maskingStep(JobRepository jobRepository, PlatformTransactionManager manager,
                               FlatFileItemReader<String> reader, TextItemProcessor processor,
                               FlatFileItemWriter<String> writer, CustomSkipListener customSkipListener) {
        return new StepBuilder("masking-step", jobRepository).<String, String> chunk(2,manager).reader(reader)
                .processor(processor)
                .writer(writer)
                .faultTolerant()
                .skip(Exception.class)
                .skipLimit(2)
                .listener(customSkipListener)
                .build();

    }
}
