package com.example.userServices.controller;

import com.example.userServices.dto.request.ProfileRequest;
import com.example.userServices.dto.response.ProfileResponse;
import com.example.userServices.services.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final ProfileService profileService;

    @PostMapping("/profile")
    public ResponseEntity<ProfileResponse> getProfile(
            @RequestBody ProfileRequest request) {

        ProfileResponse response = profileService.getProfile(request);
        return ResponseEntity.ok(response);
    }
}