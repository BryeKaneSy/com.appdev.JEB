package com.appdev.JEB.entity;

import jakarta.persistence.*;

@Entity
public class Eventlink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String eventName;
    private String eventUrl;
    private String date;

    public Eventlink() {}

    public Eventlink(String eventName, String eventUrl, String date) {
        this.eventName = eventName;
        this.eventUrl = eventUrl;
        this.date = date;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public String getEventUrl() { return eventUrl; }
    public void setEventUrl(String eventUrl) { this.eventUrl = eventUrl; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}
