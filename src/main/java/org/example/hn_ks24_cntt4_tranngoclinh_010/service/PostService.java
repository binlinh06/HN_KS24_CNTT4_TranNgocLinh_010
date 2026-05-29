package org.example.hn_ks24_cntt4_tranngoclinh_010.service;

import org.example.hn_ks24_cntt4_tranngoclinh_010.dto.PostRequest;
import org.example.hn_ks24_cntt4_tranngoclinh_010.dto.PostResponse;
import org.springframework.data.domain.Page;

public interface PostService {
    PostResponse create(PostRequest request);

    Page<PostResponse> getAll(int page, int size);

    PostResponse updateAll(Long id, PostRequest request);

    PostResponse updatePartial(Long id, PostRequest request);

    void delete(Long id,String type);

    Page<PostResponse> search(String username, String content, int page, int size);
}
