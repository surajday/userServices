package com.example.userServices.services;

import com.example.userServices.dto.request.ProfileRequest;
import com.example.userServices.dto.response.ProfileResponse;
import com.example.userServices.entity.User;
import com.example.userServices.entity.UserSession;
import com.example.userServices.repository.UserRepository;
import com.example.userServices.repository.UserSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final UserRepository userRepository;
    private final UserSessionRepository sessionRepository;
    private final JwtService jwtService;

    public ProfileResponse getProfile(ProfileRequest request) {

        // Step 1: Find active session using UUID
        UserSession session = sessionRepository
                .findByUuidAndIsActiveTrue(request.getUuid())
                .orElseThrow(() -> new RuntimeException("Session not found"));

        // Step 2: Validate JWT
        String jwt = session.getJwt();

        if (!jwtService.validateTokenforUser(jwt)) {
            throw new RuntimeException("Invalid or Expired Token");
        }

        // Step 3: Get userId from JWT
        //Long userId = jwtService.getUserIdFromToken(jwt);

        // Step 4: Find User using userId
        User user = userRepository.findById(session.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Step 5: Return Profile
        return ProfileResponse.builder()
                .uuid(session.getUuid())   // or user.getUuid() if User has UUID
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .username(user.getUsername())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .gender(user.getGender())
                .dateOfBirth(user.getDateOfBirth())
                .role(user.getRole())
                .build();
    }
}