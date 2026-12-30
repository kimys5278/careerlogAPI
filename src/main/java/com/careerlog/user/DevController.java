package com.careerlog.user;

import com.careerlog.auth.JwtProvider;
import com.careerlog.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 로컬 테스트용 토큰 발급. local 프로필에서만 빈으로 등록된다.
 */
@Profile("local")
@RestController
@RequiredArgsConstructor
public class DevController {
    private final JwtProvider jwtProvider;

    @PostMapping("/api/dev/login")
    public ApiResponse<String> login(@RequestParam Long userId) {
        return ApiResponse.ok(jwtProvider.createAccessToken(userId));
    }
}
