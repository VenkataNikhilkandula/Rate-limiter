//package com.ratelimiter.security;
//
//import com.ratelimiter.entity.User;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Collection;
//import java.util.List;
//
//@Getter
//@AllArgsConstructor
//public class JwtTokenProvider implements UserDetails {
//
//    private Long id;
//    private String username;
//    private String password;
//    private String apiKey;
//    private String role;
//    private boolean enabled;
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
//    }
//
//    @Override
//    public String getPassword() {
//        return password;
//    }
//
//    @Override
//    public String getUsername() {
//        return username;
//    }
//
//    @Override
//    public boolean isAccountNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isAccountNonLocked() {
//        return true;
//    }
//
//    @Override
//    public boolean isCredentialsNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isEnabled() {
//        return enabled;
//    }
//
//    public static JwtTokenProvider build(User user) {
//        return new JwtTokenProvider(
//                user.getId(),
//                user.getUsername(),
//                user.getPassword(),
//                user.getApiKey(),
//                user.getRole(),
//                user.getEnabled()
//        );
//    }
//
//	public boolean validateToken(String token) {
//		// TODO Auto-generated method stub
//		return false;
//	}
//
//	public String getUsernameFromToken(String token) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//}


package com.ratelimiter.security;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

//@Component
//public class JwtTokenProvider {
//
//    public String generateToken(String username) {
//        return "dummy-token"; // replace with real JWT logic
//    }
//
//    public boolean validateToken(String token) {
//        return true;
//    }
//
//    public String getUsernameFromToken(String token) {
//        return "user";
//    }
//}

@Component
public class JwtTokenProvider {
    public String generateToken(String username) {
        return "test-token";
    }

    public boolean validateToken(String token) {
        return token != null && !token.isEmpty();
    }
}