package com.blog.service;

import com.blog.model.Posteo;
import com.blog.repository.IposteoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PosteoService implements IservicePosteo {

    private final IposteoRepository posteoRepository;

    // Inyección por constructor
    public PosteoService(IposteoRepository posteoRepository) {
        this.posteoRepository = posteoRepository;
    }

    @Override
    public List<Posteo> findAll() {
        return posteoRepository.findAll();
    }

    @Override
    public Posteo findById(Long id) {
        return posteoRepository.findById(id);
    }

    @Override
    public void save(Posteo posteo) {
        posteoRepository.save(posteo);
    }
}