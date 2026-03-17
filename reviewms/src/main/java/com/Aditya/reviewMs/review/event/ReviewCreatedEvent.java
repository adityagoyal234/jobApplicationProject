package com.Aditya.reviewMs.review.event;

public class ReviewCreatedEvent {

    private Long reviewId;
    private Long companyId;
    private String title;
    private String description;
    private Double rating;

    public ReviewCreatedEvent() {}

    public ReviewCreatedEvent(Long reviewId, Long companyId, String title, String description, Double rating) {
        this.reviewId = reviewId;
        this.companyId = companyId;
        this.title = title;
        this.description = description;
        this.rating = rating;
    }

    public Long getReviewId() {
        return reviewId;
    }

    public void setReviewId(Long reviewId) {
        this.reviewId = reviewId;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }
}