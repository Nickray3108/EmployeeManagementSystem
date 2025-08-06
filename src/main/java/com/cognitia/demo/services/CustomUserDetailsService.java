package com.cognitia.demo.services;

import com.cognitia.demo.repository.EmployeeDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    EmployeeDetailsRepository employeeDetailsRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        var user = employeeDetailsRepository.findByUsername(username);

        if(user != null) {
            return User.builder().
                    username(user.getUsername()).
                    password(user.getPassword()).
                    roles(user.getRole().getName()).
                    build();
        } else  {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }
    }
}
