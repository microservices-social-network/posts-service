package com.danielfrias.posts_service.service;

import com.danielfrias.posts_service.model.Post;
import com.danielfrias.posts_service.repository.IPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService implements IPostService {

    @Autowired
    private IPostRepository postRepository;

    @Override
    public List<Post> getPostsByUserId(Long user_id) {
        return postRepository.findPostsByUserId(user_id);
    }
}
