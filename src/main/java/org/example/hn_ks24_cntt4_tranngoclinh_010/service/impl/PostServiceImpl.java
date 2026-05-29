package org.example.hn_ks24_cntt4_tranngoclinh_010.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.hn_ks24_cntt4_tranngoclinh_010.dto.PostRequest;
import org.example.hn_ks24_cntt4_tranngoclinh_010.dto.PostResponse;
import org.example.hn_ks24_cntt4_tranngoclinh_010.entity.Post;
import org.example.hn_ks24_cntt4_tranngoclinh_010.entity.PostStatus;
import org.example.hn_ks24_cntt4_tranngoclinh_010.exception.NotFoundException;
import org.example.hn_ks24_cntt4_tranngoclinh_010.repository.PostRepository;
import org.example.hn_ks24_cntt4_tranngoclinh_010.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository repository;
    private PostResponse toDTO(Post m) {
        return PostResponse.builder()
                .id(m.getId())
                .username(m.getUsername())
                .content(m.getContent())
                .likes(m.getLikes())
                .status(m.getStatus().name())
                .build();
    }

    @Override
    public PostResponse create(PostRequest request) {
        Post m = Post.builder()
                .username(request.getUsername())
                .content(request.getContent())
                .likes(request.getLikes())
                .status(PostStatus.valueOf(request.getStatus()))
                .build();
        repository.save(m);
        return toDTO(m);
    }

    @Override
    public Page<PostResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findByIsDeletedFalse(pageable)
                .map(this::toDTO);
    }

    @Override
    public PostResponse updateAll(Long id, PostRequest request) {
        Post m = repository.findById(id)
                .filter(x -> !x.isDeleted())
                .orElseThrow(() -> new NotFoundException("Ko tìm thấy bài"));

        m.setUsername(request.getUsername());
        m.setContent(request.getContent());
        m.setLikes(request.getLikes());
        m.setStatus(PostStatus.valueOf(request.getStatus()));
        return toDTO(repository.save(m));
    }

    @Override
    public PostResponse updatePartial(Long id, PostRequest request) {
        Post m = repository.findById(id)
                .filter(x -> !x.isDeleted())
                .orElseThrow(() -> new NotFoundException("Ko tìm thấy bài"));
        if (request.getUsername() != null) {
            m.setUsername(request.getUsername());
        }
        if (request.getContent() != null) {
            m.setContent(request.getContent());
        }
        if (request.getLikes() > 0){
            m.setLikes(request.getLikes());
        }
        if (request.getStatus() != null) {
            m.setStatus(PostStatus.valueOf(request.getStatus()));
        }
        return toDTO(repository.save(m));
    }

    @Override
    public void delete(Long id, String type) {
        Post m = repository.findById(id)
                .orElseThrow(()->new NotFoundException("Ko tìm thấy bài"));
        if ("SOFT".equalsIgnoreCase(type)){
            m.setDeleted(true);
            repository.save(m);
        }else {
            repository.deleteById(id);
        }

    }

    @Override
    public Page<PostResponse> search(String username, String content, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        if(username != null){
            return repository.findByIsDeletedFalseAndUsernameContainingIgnoreCase(username , pageable)
                    .map(this::toDTO);
        }
        if(content != null){
            return repository.findByIsDeletedFalseAndContentContainingIgnoreCase(content , pageable)
                    .map(this::toDTO);
        }
        return repository.findByIsDeletedFalse(pageable)
                .map(this::toDTO);
    }
}
