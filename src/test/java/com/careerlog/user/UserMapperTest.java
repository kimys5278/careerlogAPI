package com.careerlog.user;

import static org.assertj.core.api.Assertions.assertThat;

import com.careerlog.TestcontainersConfig;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

@MybatisTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfig.class)
class UserMapperTest {

    @Autowired
    UserMapper userMapper;

    @Test
    void insertAndFind() {
        User user = User.builder()
                .githubId(12345L)
                .login("dev-kim")
                .name("김개발")
                .build();

        userMapper.insert(user);

        assertThat(user.getId()).isNotNull();
        User found = userMapper.findByGithubId(12345L).orElseThrow();
        assertThat(found.getLogin()).isEqualTo("dev-kim");
        assertThat(found.getCreatedAt()).isNotNull();
    }
}
