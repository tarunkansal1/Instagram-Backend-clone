package com.tarun.instagram_clone.security;

import com.tarun.instagram_clone.entities.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Getter
public class UserPrincipal implements UserDetails {

    private final Long uid;
    private final String uname;
    private final String uemail;
    private final String password;

    public UserPrincipal(User user) {
        this.uid      = user.getUid();
        this.uname    = user.getUname();
        this.uemail   = user.getUemail();
        this.password = user.getUPass();
    }

    public static UserPrincipal of(User user) {
        return new UserPrincipal(user);
    }

    // ── UserDetails contract ──────────────────────────────────────────────
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();   // extend with roles when needed
    }

    @Override
    public String getUsername() {
        return uname;
    }

    @Override public boolean isAccountNonExpired()    { return true; }
    @Override public boolean isAccountNonLocked()     { return true; }
    @Override public boolean isCredentialsNonExpired(){ return true; }
    @Override public boolean isEnabled()              { return true; }
}
