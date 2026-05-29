package org.example.hn_ks24_cntt4_tranngoclinh_010.repository;

import org.example.hn_ks24_cntt4_tranngoclinh_010.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
    Page<Post> findByIsDeletedFalse(Pageable pageable);

    Page<Post> findByIsDeletedFalseAndUsernameContainingIgnoreCase(String username, Pageable pageable);

    Page<Post> findByIsDeletedFalseAndContentContainingIgnoreCase(String content, Pageable pageable);
}
