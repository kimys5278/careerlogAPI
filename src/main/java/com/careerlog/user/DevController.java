package com.careerlog.user;

import com.careerlog.auth.JwtProvider;
import com.careerlog.common.response.ApiResponse;
import io.jsonwebtoken.JwtParser;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DevController {
    private final JwtProvider jwtProvider;

    @PostMapping("/api/dev/login")
    public ApiResponse<String> login (@RequestParam Long userId){
        return ApiResponse.ok(jwtProvider.createAccessToken(userId));
    }
}
