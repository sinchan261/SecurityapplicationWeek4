package com.example.SecurityapplicationWeek4.Services;


import com.example.SecurityapplicationWeek4.dto.PostDto;

import java.util.List;


public interface PostService {
List<PostDto>getAllPosts();
PostDto createNewPost(PostDto inputPost);

}
