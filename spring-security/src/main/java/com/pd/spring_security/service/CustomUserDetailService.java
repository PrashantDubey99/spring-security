package com.pd.spring_security.service;

import com.pd.spring_security.entity.Users;
import com.pd.spring_security.repository.UsersDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    private UsersDetailsRepository usersDetailsRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return usersDetailsRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
    }
}
