package org.example.hn_ks24_cntt4_tranngoclinh_010.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Builder
public class PostRequest  {
    @NotBlank(message = "Tên ko được để trống")
    private String username;

    @NotBlank(message = "Tên ko được để trống")
    private String content;

    @Min(value = 1, message = "Phải lớn hơn 0")
    private int likes;

    private String status;
}
