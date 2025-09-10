package com.blog.controller;

import com.blog.model.Posteo;
import com.blog.service.IservicePosteo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/posteos")
public class PosteoController {

    private final IservicePosteo posteoService;

    // Inyección por constructor
    public PosteoController(IservicePosteo posteoService) {
        this.posteoService = posteoService;
    }

    // GET /posteos - Obtener todos los posteos
    @GetMapping
    public ResponseEntity<List<Posteo>> getAllPosteos() {
        List<Posteo> posteos = posteoService.findAll();
        return ResponseEntity.ok(posteos);
    }

    // GET /posteos/{id} - Obtener posteo por ID
    @GetMapping("/{id}")
    public ResponseEntity<Posteo> getPosteoById(@PathVariable Long id) {
        Posteo posteo = posteoService.findById(id);

        if (posteo != null) {
            return ResponseEntity.ok(posteo);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /posteos/crear - Crear nuevo posteo
    @PostMapping("/crear")
    public ResponseEntity<Posteo> crearPosteo(@RequestBody Posteo posteo) {
        try {
            posteoService.save(posteo);
            return ResponseEntity.status(HttpStatus.CREATED).body(posteo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}