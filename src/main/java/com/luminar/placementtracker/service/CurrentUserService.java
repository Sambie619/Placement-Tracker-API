package com.luminar.placementtracker.service;

import com.luminar.placementtracker.entity.AppUser;
import com.luminar.placementtracker.exception.BadRequestException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {

    public AppUser getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof AppUser user)) {
            throw new BadRequestException("No authenticated user context found");
        }
        return user;
    }
}
