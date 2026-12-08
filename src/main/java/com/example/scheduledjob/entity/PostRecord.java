package com.example.scheduledjob.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity
public class PostRecord {
    @Column(name = "userid")
    private int userId;
    @Id
    private int id;
    private String title;

    @Column(length = 1000)
    private String body;

    public PostRecord( ) {

    }

    public PostRecord(int id, int userId, String title, String body) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.body = body;
    }


    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBody() { return body;
    }
    public void setBody(String body) { this.body = body; }
}