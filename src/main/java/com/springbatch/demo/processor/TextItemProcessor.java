package com.springbatch.demo.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class TextItemProcessor implements ItemProcessor<String, String> {
    @Override
    public String process(String message) throws Exception {
        return message+" : "+message;
    }
}
