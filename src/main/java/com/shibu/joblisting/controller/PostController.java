package com.shibu.joblisting.controller;

import com.shibu.joblisting.repository.PostRepository;
import com.shibu.joblisting.model.Post;
import com.shibu.joblisting.repository.SearchRepository;
import com.shibu.joblisting.repository.SearchRepositoryImpl;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;



@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class PostController
{
    @Autowired
    PostRepository repo;

    @Autowired
    SearchRepository srepo;

    @Hidden
    @RequestMapping(value="/")
   public void redirect(HttpServletResponse response) throws IOException {

        response.sendRedirect("/swagger-ui/index.html");
   }

   @GetMapping("/allPosts")
   @CrossOrigin
   public List<Post> getAllPosts()
   {
     return   repo.findAll();
   }
   @GetMapping("/posts/{text}")
    public List<Post> search(@PathVariable String text){
        return srepo.findByText(text);
    }


    @PostMapping("/posts")
    public Post addPost(@RequestBody Post post) {
        return repo.save(post);
    }
}
