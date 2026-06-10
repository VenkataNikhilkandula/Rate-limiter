//package com.ratelimiter.dto.response;
//
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//public class AuthResponse {
//
//    private String accessToken;
//
//    private String tokenType;
//
//    private String username;
//
//    private String role;
//
//	public void setMessage(String string) {
//		// TODO Auto-generated method stub
//		
//	}
//}


package com.ratelimiter.dto.response;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String username;
    private String message;
}