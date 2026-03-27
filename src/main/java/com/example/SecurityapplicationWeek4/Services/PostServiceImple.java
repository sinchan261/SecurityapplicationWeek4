package com.example.SecurityapplicationWeek4.Services;


import com.example.SecurityapplicationWeek4.Exceptions.ResourceNotFoundexception;
import com.example.SecurityapplicationWeek4.dto.PostDto;
import com.example.SecurityapplicationWeek4.entities.PostEntity;
import com.example.SecurityapplicationWeek4.entities.UserEntity;
import com.example.SecurityapplicationWeek4.repositories.PostRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImple implements PostService {

    public PostServiceImple(@Autowired PostRepository postRepository, @Autowired ModelMapper modelMapper) {
        this.postRepository = postRepository;
        this.modelMapper = modelMapper;
    }


    private final PostRepository postRepository;

    private final ModelMapper modelMapper;

    @Override
    public List<PostDto> getAllPosts() {
        return postRepository.findAll().stream().map(postEntity -> modelMapper.map(postEntity, PostDto.class)).toList();
    }



    @Override
    public PostDto createNewPost(PostDto inputpost) {

        PostEntity postEntity = modelMapper.map(inputpost, PostEntity.class);
         return modelMapper.map(postRepository.save(postEntity),PostDto.class);

    }

    public PostDto getPostById(Long postId) {
        UserEntity userEntity = (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        System.out.println(userEntity);
        PostEntity postEntity = postRepository.findById(postId).orElseThrow(()->{
            return new ResourceNotFoundexception("Resource is not found with this id"+postId);
        });


        return modelMapper.map(postEntity,PostDto.class);


    }

    public PostDto UpdatePost(PostDto postDto,Long postid) {
               PostEntity postEntity = postRepository.findById(postid).orElseThrow(()->new ResourceNotFoundexception("Resource is not found in this id :"+postid));

               postDto.setId(postid);
               modelMapper.map(postDto,postEntity);
               PostEntity savedPostEntity = postRepository.save(postEntity);
               return modelMapper.map(savedPostEntity,PostDto.class);
    }
}