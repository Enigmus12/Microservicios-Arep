package eci.edu.co.experimentalArep.repository;

import eci.edu.co.experimentalArep.model.Hilo;
import eci.edu.co.experimentalArep.model.Post;
import eci.edu.co.experimentalArep.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryRepositories {

    private final Map<Long, Usuario> usuarios = new ConcurrentHashMap<>();
    private final Map<Long, Hilo> hilos = new ConcurrentHashMap<>();
    private final Map<Long, Post> posts = new ConcurrentHashMap<>();

    private final AtomicLong userSeq = new AtomicLong(0);
    private final AtomicLong hiloSeq = new AtomicLong(0);
    private final AtomicLong postSeq = new AtomicLong(0);


    public Usuario saveUsuario(Usuario u) {
        if (u.getId() == null) {
            u.setId(userSeq.incrementAndGet());
        }
        usuarios.put(u.getId(), u);
        return u;
    }

    public Usuario findUsuario(Long id) {
        return usuarios.get(id);
    }

    public List<Usuario> findAllUsuarios() {
        return new ArrayList<>(usuarios.values());
    }

    // Hilo
    public Hilo saveHilo(Hilo h) {
        if (h.getId() == null) {
            h.setId(hiloSeq.incrementAndGet());
        }
        hilos.put(h.getId(), h);
        return h;
    }

    public Hilo findHilo(Long id) {
        return hilos.get(id);
    }

    public List<Hilo> findAllHilos() {
        return new ArrayList<>(hilos.values());
    }

    // Post
    public Post savePost(Post p) {
        if (p.getId() == null) {
            p.setId(postSeq.incrementAndGet());
        }
        posts.put(p.getId(), p);
        return p;
    }

    public Post findPost(Long id) {
        return posts.get(id);
    }

    public List<Post> findAllPosts() {
        return new ArrayList<>(posts.values());
    }

    public List<Post> findPostsByHiloId(Long hiloId) {
        return posts.values().stream()
                .filter(p -> hiloId.equals(p.getHiloId()))
                .sorted((a,b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .collect(Collectors.toList());
    }

    public List<Post> findPostsByUserId(Long userId) {
        return posts.values().stream()
                .filter(p -> userId.equals(p.getUserId()))
                .sorted((a,b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .collect(Collectors.toList());
    }

    public List<Post> findStream() {
        List<Post> all = new ArrayList<>(posts.values());
        Collections.sort(all, (a,b) -> b.getCreatedAt().compareTo(a.getCreatedAt()));
        return all;
    }
}
