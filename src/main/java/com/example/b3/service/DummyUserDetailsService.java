package com.example.b3.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class DummyUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if ("po_user".equals(username)) {
            return new User("po_user", "{noop}123", Collections.singletonList(new SimpleGrantedAuthority("ROLE_PO")));
        } else if ("sm_user".equals(username)) {
            return new User("sm_user", "{noop}123", Collections.singletonList(new SimpleGrantedAuthority("ROLE_SM")));
        } else if ("dev_user".equals(username)) {
            return new User("dev_user", "{noop}123", Collections.singletonList(new SimpleGrantedAuthority("ROLE_DEV")));
        }
        throw new UsernameNotFoundException("User not found");
    }
}