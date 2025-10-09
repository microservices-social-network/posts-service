package com.danielfrias.posts_service.service;

import com.danielfrias.posts_service.model.Post;

import java.util.List;

public interface IPostService {
    public List<Post> getPostsByUserId(Long user_id);
}
