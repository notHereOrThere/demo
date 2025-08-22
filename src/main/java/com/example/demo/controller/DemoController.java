package com.example.demo.controller;

import com.example.demo.dto.PostSaveRequestDto;
import com.example.demo.entity.PostEntity;
import com.example.demo.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DemoController {

    private final PostService postService;


    @GetMapping(value = "/demo")
    public String demo() {
        return "Hello world!";
    }

    @PostMapping(value = "/save")
    public ResponseEntity<PostEntity> save(PostSaveRequestDto dto) {
        return ResponseEntity.ok(postService.savePost(dto));
    }

    @GetMapping(value = "/fetch/{id}")
    public ResponseEntity<PostEntity> getById(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @GetMapping(value = "/fetch/all")
    public ResponseEntity<List<PostEntity>> getAll() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

}
