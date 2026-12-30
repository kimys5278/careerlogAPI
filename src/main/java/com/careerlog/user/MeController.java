package com.careerlog.user;

import com.careerlog.common.response.ApiResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeController {

    @GetMapping("/api/me")
    public ApiResponse<Long> me(@AuthenticationPrincipal Long userId) {
        return ApiResponse.ok(userId);
    }
}