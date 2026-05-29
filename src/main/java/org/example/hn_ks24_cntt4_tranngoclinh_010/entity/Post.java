package org.example.hn_ks24_cntt4_tranngoclinh_010.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "posts")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Builder
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String content;
    private int likes;
    @Enumerated(EnumType.STRING)
    private PostStatus status;
    private boolean isDeleted = false;
}
