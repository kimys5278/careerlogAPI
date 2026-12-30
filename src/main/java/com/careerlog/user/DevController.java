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
 * githubId 로 가짜 사용자를 찾거나 만들고, 그 사용자의 토큰을 발급한다.
 * (projects 등 다른 테이블이 users.id 를 외래 키로 참조하므로 사용자 행이 실제로 있어야 한다)
 */
@Profile("local")
@RestController
@RequiredArgsConstructor
public class DevController {

    private final JwtProvider jwtProvider;
    private final UserMapper userMapper;

    @PostMapping("/api/dev/login")
    public ApiResponse<String> login(@RequestParam(defaultValue = "1") Long githubId) {
        User user = userMapper.findByGithubId(githubId).orElseGet(() -> {
            User created = User.builder()
                    .githubId(githubId)
                    .login("dev-user-" + githubId)
                    .name("개발용 사용자 " + githubId)
                    .build();
            userMapper.insert(created);
            return created;
        });
        return ApiResponse.ok(jwtProvider.createAccessToken(user.getId()));
    }
}
