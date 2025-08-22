package com.example.demo.service;

import com.example.demo.dto.PostSaveRequestDto;
import com.example.demo.entity.PostEntity;
import com.example.demo.repo.PostRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    public PostEntity savePost(PostSaveRequestDto postSaveRequestDto) {
        return postRepository.save(new PostEntity(
                null,
                postSaveRequestDto.getName(),
                postSaveRequestDto.getText()
        ));
    }

    public List<PostEntity> getAllPosts() {
        return postRepository.findAll();
    }

    public PostEntity getPostById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with id: " + id + " not found"));
    }
}
