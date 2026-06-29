package com.blogpost.blog_post.dto.request;

import com.blogpost.blog_post.annotation.ValidPassword;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterRequest {

    @NotNull
    @Size(min = 3, message = "size must be greater than or equal to 3")
    private String name;
    @NotBlank
    @Email
    private String email;
    @ValidPassword
    private String password;

}
