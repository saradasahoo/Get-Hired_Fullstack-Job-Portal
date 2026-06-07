package com.shibu.joblisting.repository;

import com.shibu.joblisting.model.Post;

import java.util.List;

public interface SearchRepository {

List<Post> findByText(String text);
}
