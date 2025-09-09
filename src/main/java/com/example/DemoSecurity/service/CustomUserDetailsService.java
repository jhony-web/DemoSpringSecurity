package com.example.DemoSecurity.service;

import com.example.DemoSecurity.entity.UserEntity;
import com.example.DemoSecurity.reposity.UserReposity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserReposity repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {


        UserEntity user = repo.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("Usuario no encontrado"+username));

        List<SimpleGrantedAuthority> authorityList = user.getRoles().stream()
                .map(role-> new SimpleGrantedAuthority("ROLE_"+ role))
                .collect(Collectors.toUnmodifiableList());


        //retorna user
        return new User( user.getUsername(),
                user.getPassword(),
                user.isEnable(),
                true,
                true,
                true,
                authorityList



        );


    }
}
