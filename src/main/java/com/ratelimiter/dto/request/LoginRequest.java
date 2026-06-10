//package com.ratelimiter.dto.request;
//
//import jakarta.validation.constraints.NotBlank;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class LoginRequest {
//
//    @NotBlank(message = "Username is required")
//    private String username;
//
//    @NotBlank(message = "Password is required")
//    private String password;
//}

package com.ratelimiter.dto.request;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}