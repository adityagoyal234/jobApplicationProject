package com.Aditya.reviewMs.review.producer;

import com.Aditya.reviewMs.review.event.ReviewCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ReviewEventProducer {

    private final KafkaTemplate<String, ReviewCreatedEvent> kafkaTemplate;

    public ReviewEventProducer(KafkaTemplate<String, ReviewCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendReviewCreatedEvent(ReviewCreatedEvent event) {
        kafkaTemplate.send("review-events", event);
    }
}