package com.careerlog.project;

import static org.assertj.core.api.Assertions.assertThat;

import com.careerlog.TestcontainersConfig;
import com.careerlog.user.User;
import com.careerlog.user.UserMapper;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

@MybatisTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfig.class)
class ProjectMapperTest {

    @Autowired ProjectMapper projectMapper;
    @Autowired UserMapper userMapper;

    Long userId;
    Long otherUserId;

    @BeforeEach
    void setUp() {
        userId = createUser(1001L);
        otherUserId = createUser(1002L);
    }

    @Test
    @DisplayName("저장하고 내 프로젝트만 조회된다")
    void insertAndFindOnlyMine() {
        Project project = Project.builder()
                .userId(userId).name("주문 시스템 리뉴얼")
                .startedOn(LocalDate.of(2026, 10, 1)).build();
        projectMapper.insert(project);

        assertThat(project.getId()).isNotNull();
        assertThat(projectMapper.findAllByUserId(userId)).hasSize(1);
        assertThat(projectMapper.findByIdAndUserId(project.getId(), userId)).isPresent();
        // 다른 사용자로는 안 보인다
        assertThat(projectMapper.findByIdAndUserId(project.getId(), otherUserId)).isEmpty();
    }

    @Test
    @DisplayName("같은 사용자 안에서 이름 중복을 확인한다")
    void existsByName() {
        Project project = Project.builder().userId(userId).name("정산 배치").build();
        projectMapper.insert(project);

        assertThat(projectMapper.existsByName(userId, "정산 배치", null)).isTrue();
        assertThat(projectMapper.existsByName(userId, "정산 배치", project.getId())).isFalse();
        assertThat(projectMapper.existsByName(otherUserId, "정산 배치", null)).isFalse();
    }

    @Test
    @DisplayName("다른 사용자의 프로젝트는 삭제되지 않는다")
    void cannotDeleteOthers() {
        Project project = Project.builder().userId(userId).name("온보딩").build();
        projectMapper.insert(project);

        assertThat(projectMapper.delete(project.getId(), otherUserId)).isZero();
        assertThat(projectMapper.delete(project.getId(), userId)).isEqualTo(1);
    }

    private Long createUser(Long githubId) {
        User user = User.builder().githubId(githubId).login("user" + githubId).build();
        userMapper.insert(user);
        return user.getId();
    }
}
