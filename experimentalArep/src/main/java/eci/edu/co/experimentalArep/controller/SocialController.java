package eci.edu.co.experimentalArep.controller;

import eci.edu.co.experimentalArep.model.Hilo;
import eci.edu.co.experimentalArep.model.Post;
import eci.edu.co.experimentalArep.model.Usuario;
import eci.edu.co.experimentalArep.service.SocialService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SocialController {

    private final SocialService service;

    public SocialController(SocialService service) {
        this.service = service;
    }

    @PostMapping("/users")
    public ResponseEntity<Usuario> createUser(@RequestBody Map<String,String> body) {
        String username = body.get("username");
        if (username == null || username.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Usuario u = service.createUser(username);
        return new ResponseEntity<>(u, HttpStatus.CREATED);
    }

    @PostMapping("/threads")
    public ResponseEntity<Hilo> createThread(@RequestBody Map<String,String> body) {
        String title = body.get("title");
        if (title == null || title.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Hilo h = service.createHilo(title);
        return new ResponseEntity<>(h, HttpStatus.CREATED);
    }

    @PostMapping("/threads/{threadId}/posts")
    public ResponseEntity<?> createPost(@PathVariable Long threadId, @RequestBody Map<String,Object> body) {
        Object uid = body.get("userId");
        Object content = body.get("content");
        if (uid == null || content == null) {
            return ResponseEntity.badRequest().body(Map.of("error","userId and content are required"));
        }
        Long userId;
        try {
            userId = Long.valueOf(String.valueOf(uid));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error","userId must be numeric"));
        }
        String text = String.valueOf(content);
        if (text.length() > 140) {
            return ResponseEntity.badRequest().body(Map.of("error","content exceeds 140 characters"));
        }
        Post p = service.createPost(userId, threadId, text);
        if (p == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","user or thread not found"));
        }
        return new ResponseEntity<>(p, HttpStatus.CREATED);
    }

    @GetMapping("/stream")
    public ResponseEntity<List<Post>> getStream() {
        return ResponseEntity.ok(service.getStream());
    }

    @GetMapping("/threads/{threadId}/posts")
    public ResponseEntity<List<Post>> getThreadPosts(@PathVariable Long threadId) {
        return ResponseEntity.ok(service.getPostsByHilo(threadId));
    }

    @GetMapping("/users/{userId}/posts")
    public ResponseEntity<List<Post>> getUserPosts(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getPostsByUser(userId));
    }
}
