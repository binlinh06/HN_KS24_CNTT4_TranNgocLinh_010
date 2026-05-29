package org.example.hn_ks24_cntt4_tranngoclinh_010.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hn_ks24_cntt4_tranngoclinh_010.dto.PostRequest;
import org.example.hn_ks24_cntt4_tranngoclinh_010.dto.PostResponse;
import org.example.hn_ks24_cntt4_tranngoclinh_010.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService service;

    @PostMapping
    public PostResponse create(
            @Valid
            @RequestBody
            PostRequest request) {
        return service.create(request);
    }

    @GetMapping
    public Page<PostResponse> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.getAll(page, size);
    }

    @PutMapping("/{id}")
    public PostResponse updatePut(
            @PathVariable Long id,
            @Valid @RequestBody PostRequest request) {
        return service.updateAll(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id,
            @RequestParam(defaultValue = "SOFT") String type
    ){
        service.delete(id, type);
        return "Xóa thành công";
    }

    @GetMapping("/search")
    public Page<PostResponse> search(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String content,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return service.search(username, content, page, size);
    }
}
