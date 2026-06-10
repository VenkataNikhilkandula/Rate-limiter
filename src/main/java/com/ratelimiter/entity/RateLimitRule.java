//package com.ratelimiter.entity;
//
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Collection;
//
//@Getter
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//public class RateLimitRule implements UserDetails {
//
//    private Long id;
//
//    private String username;
//
//    private String password;
//
//    private String apiKey;
//
//    private Collection<? extends GrantedAuthority> authorities;
//
//    private boolean enabled;
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return authorities;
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
//    /**
//     * Account not expired
//     */
//    @Override
//    public boolean isAccountNonExpired() {
//        return true;
//    }
//
//    /**
//     * Account not locked
//     */
//    @Override
//    public boolean isAccountNonLocked() {
//        return true;
//    }
//
//    /**
//     * Credentials not expired
//     */
//    @Override
//    public boolean isCredentialsNonExpired() {
//        return true;
//    }
//
//    /**
//     * User enabled
//     */
//    @Override
//    public boolean isEnabled() {
//        return enabled;
//    }
//
//	public void setEndpoint(String endpoint) {
//		// TODO Auto-generated method stub
//		
//	}
//
//	public void setMaxRequests(Integer maxRequests) {
//		// TODO Auto-generated method stub
//		
//	}
//
//	public void setWindowSizeSeconds(Integer windowSizeSeconds) {
//		// TODO Auto-generated method stub
//		
//	}
//
//	public void setActive(Boolean active) {
//		// TODO Auto-generated method stub
//		
//	}
//
//	public long getWindowSizeSeconds() {
//		// TODO Auto-generated method stub
//		return 0;
//	}
//
//	public Long getMaxRequests() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//}



package com.ratelimiter.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rate_limit_rules")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RateLimitRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String endpoint;
    private Integer maxRequests;
    private Integer windowSizeSeconds;
    private Boolean active;
}