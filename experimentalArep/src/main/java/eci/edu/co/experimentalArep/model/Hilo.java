package eci.edu.co.experimentalArep.model;

import java.util.ArrayList;
import java.util.List;

public class Hilo {

    private Long id;
    private String title;
    private List<Long> postIds = new ArrayList<>();

    public Hilo() {}

    public Hilo(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Long> getPostIds() {
        return postIds;
    }

    public void addPostId(Long postId) {
        this.postIds.add(postId);
    }
}
