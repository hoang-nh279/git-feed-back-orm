package com.codegym.feedbackorm.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "feedbacks")
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String author;
    String content;
    Integer rating;
    Integer likes = 0;
    LocalDate createdDate = LocalDate.now();

    public Feedback() {
    }

    public Feedback(Long id, String author, String content, Integer rating, Integer likes, LocalDate createdDate) {
        this.id = id;
        this.author = author;
        this.content = content;
        this.rating = rating;
        this.likes = likes;
        this.createdDate = createdDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public Integer getLikes() {
        return likes;
    }

    public void setLikes(Integer likes) {
        this.likes = likes;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "Feedback{" +
                "id=" + id +
                ", author='" + author + '\'' +
                ", content='" + content + '\'' +
                ", rating=" + rating +
                ", likes=" + likes +
                ", createdDate=" + createdDate +
                '}';
    }
}
