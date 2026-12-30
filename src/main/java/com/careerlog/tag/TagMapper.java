package com.careerlog.tag;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TagMapper {

    /** 자동완성: keyword 가 없으면 전체, 있으면 이름에 포함된 것 */
    List<Tag> search(@Param("userId") Long userId,
                     @Param("keyword") String keyword,
                     @Param("limit") int limit);

    int delete(@Param("id") Long id, @Param("userId") Long userId);

    // ---- 3단계(오늘 기록)에서 사용 ----

    /** 없는 이름만 새로 넣기 (UNIQUE(user_id, name) 덕분에 있는 건 무시됨) */
    void insertIgnore(@Param("userId") Long userId, @Param("names") List<String> names);

    List<Tag> findByNames(@Param("userId") Long userId, @Param("names") List<String> names);
}
