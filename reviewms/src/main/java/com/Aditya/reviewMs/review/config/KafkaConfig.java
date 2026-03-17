package com.Aditya.reviewMs.review.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic reviewEventsTopic() {
        return new NewTopic("review-events",
                3,
                (short) 1
        );
    }
}
