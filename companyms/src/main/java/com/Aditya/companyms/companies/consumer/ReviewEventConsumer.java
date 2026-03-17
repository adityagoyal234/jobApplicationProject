package com.Aditya.companyms.companies.consumer;

import com.Aditya.companyms.companies.event.ReviewCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ReviewEventConsumer {

    @KafkaListener(topics = "review-events", groupId = "company-group")
    public void handleReviewCreatedEvent(ReviewCreatedEvent event) {
        System.out.println("Received review for company: " + event.getCompanyId());
    }
}