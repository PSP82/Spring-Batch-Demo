package com.springbatch.demo.reader;

import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class ReaderConfig {

    @Bean
    protected FlatFileItemReader<String> reader(){
        return new FlatFileItemReaderBuilder<String>()
                .resource(new ClassPathResource("data-file.csv"))
                .name("csv-reader")
                .lineMapper((line, lineNumber)-> line)
                .build();
    }
}
