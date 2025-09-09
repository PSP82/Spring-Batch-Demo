package com.springbatch.demo.job;

import com.springbatch.demo.listener.BatchJobCompletedListener;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JobConfig {

    @Bean
    protected Job maskingJob(JobRepository jobRepository, Step maskingStep, BatchJobCompletedListener jobCompletedListener) {
        return new JobBuilder("masking-job", jobRepository)
                .start(maskingStep)
                .listener(jobCompletedListener)
                .build();
    }
}
