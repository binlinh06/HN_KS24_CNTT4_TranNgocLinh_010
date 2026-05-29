package org.example.hn_ks24_cntt4_tranngoclinh_010.dto;

import lombok.*;

@Getter
@Setter
@Builder
public class PostResponse {
    private Long id;
    private String username;
    private String content;
    private int likes;
    private String status;
}
