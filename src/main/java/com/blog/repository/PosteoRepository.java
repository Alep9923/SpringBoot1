package com.blog.repository;

import com.blog.model.Posteo;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PosteoRepository implements IposteoRepository {

    private List<Posteo> posteos;
    private Long nextId = 3L;

    public PosteoRepository() {
        // Inicializar lista con posteos de ejemplo
        posteos = new ArrayList<>();
        posteos.add(new Posteo(1L, "Mi primer post", "Juan Pérez"));
        posteos.add(new Posteo(2L, "Aprendiendo Spring Boot", "María García"));
    }

    @Override
    public List<Posteo> findAll() {
        return new ArrayList<>(posteos);
    }

    @Override
    public Posteo findById(Long id) {
        return posteos.stream()
                .filter(posteo -> posteo.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(Posteo posteo) {
        if (posteo.getId() == null) {
            posteo.setId(nextId++);
        }

        // Si ya existe, actualizar
        Posteo existente = findById(posteo.getId());
        if (existente != null) {
            posteos.remove(existente);
        }

        posteos.add(posteo);
    }
}
