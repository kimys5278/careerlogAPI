package com.careerlog.user;

import java.util.Optional;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {

    void insert(User user);

    Optional<User> findById(Long id);

    Optional<User> findByGithubId(Long githubId);
}
