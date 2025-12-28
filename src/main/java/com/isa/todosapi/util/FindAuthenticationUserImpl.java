package com.isa.todosapi.util;

import com.isa.todosapi.entity.User;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class FindAuthenticationUserImpl implements FindAuthenticationUser {

    @Override
    public User getAuthenticatedUser() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal().equals("anonymousUser") ){
            throw new AccessDeniedException("Authentication required");//Runtime exception, no need to declare in method signature
        }

        return (User) authentication.getPrincipal();
    }
}
