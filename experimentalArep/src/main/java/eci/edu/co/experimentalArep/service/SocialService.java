package eci.edu.co.experimentalArep.service;

import eci.edu.co.experimentalArep.model.Hilo;
import eci.edu.co.experimentalArep.model.Post;
import eci.edu.co.experimentalArep.model.Usuario;
import eci.edu.co.experimentalArep.repository.InMemoryRepositories;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {

    private final InMemoryRepositories repo;

    public SocialService(InMemoryRepositories repo) {
        this.repo = repo;
    }

    public Usuario createUser(String username) {
        Usuario u = new Usuario();
        u.setUsername(username);
        return repo.saveUsuario(u);
    }

    public Hilo createHilo(String title) {
        Hilo h = new Hilo();
        h.setTitle(title);
        return repo.saveHilo(h);
    }

    public Post createPost(Long userId, Long hiloId, String content) {
        Usuario u = repo.findUsuario(userId);
        Hilo h = repo.findHilo(hiloId);
        if (u == null || h == null) return null;
        Post p = new Post(null, userId, hiloId, content);
        p = repo.savePost(p);
        h.addPostId(p.getId());
        repo.saveHilo(h);
        return p;
    }

    public List<Post> getStream() {
        return repo.findStream();
    }

    public List<Post> getPostsByHilo(Long hiloId) {
        return repo.findPostsByHiloId(hiloId);
    }

    public List<Post> getPostsByUser(Long userId) {
        return repo.findPostsByUserId(userId);
    }
}
