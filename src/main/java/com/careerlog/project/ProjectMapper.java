package com.careerlog.project;

import java.util.List;
import java.util.Optional;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ProjectMapper {

    void insert(Project project);

    List<Project> findAllByUserId(Long userId);

    Optional<Project> findByIdAndUserId(@Param("id") Long id, @Param("userId") Long userId);

    /** 같은 사용자 안에 같은 이름이 있는지. excludeId 는 수정할 때 자기 자신을 빼기 위함 */
    boolean existsByName(@Param("userId") Long userId,
                         @Param("name") String name,
                         @Param("excludeId") Long excludeId);

    int update(Project project);

    int delete(@Param("id") Long id, @Param("userId") Long userId);
}
