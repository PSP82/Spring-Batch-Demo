package com.springbatch.demo.writer;

import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

@Configuration
public class WriterConfig {

    @Bean
    protected FlatFileItemWriter<String> writer() {
        String fileLocation = "src/main/resources/masked-data.csv";
        return new FlatFileItemWriterBuilder<String>()
                .resource(new FileSystemResource(fileLocation))
                .name("csv-writer")
                .lineAggregator(item -> item)
                .build();
    }
}