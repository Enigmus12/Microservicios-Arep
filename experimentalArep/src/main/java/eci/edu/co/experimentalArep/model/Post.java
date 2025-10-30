package eci.edu.co.experimentalArep.model;

import java.time.Instant;

public class Post {

    private Long id;
    private Long userId;
    private Long hiloId;
    private String content;
    private Instant createdAt;

    public Post() {}

    public Post(Long id, Long userId, Long hiloId, String content) {
        this.id = id;
        this.userId = userId;
        this.hiloId = hiloId;
        this.content = content;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getHiloId() {
        return hiloId;
    }

    public void setHiloId(Long hiloId) {
        this.hiloId = hiloId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
