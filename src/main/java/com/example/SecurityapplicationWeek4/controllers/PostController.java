package com.example.SecurityapplicationWeek4.controllers;


import com.example.SecurityapplicationWeek4.Services.PostServiceImple;
import com.example.SecurityapplicationWeek4.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/posts")
@RequiredArgsConstructor
public class PostController {

    @Autowired
    PostServiceImple postServiceImple;
    @GetMapping
    public List<PostDto>getAllPosts(){
      return postServiceImple.getAllPosts();
    }
    @GetMapping("/{postId}")
 public PostDto getPostById(@PathVariable(name ="postId") Long postId){
        return postServiceImple.getPostById(postId);
 }

    @PostMapping
    public PostDto createPost(@RequestBody PostDto inputDto){
        return postServiceImple.createNewPost(inputDto);
    }
    @PutMapping("/{postId}")
    public PostDto updatePost( @RequestBody PostDto postDto ,@PathVariable(name="postId") Long postId){
        return postServiceImple.UpdatePost(postDto,postId);
    }
}
