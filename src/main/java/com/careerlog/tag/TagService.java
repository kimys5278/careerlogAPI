package com.careerlog.tag;

import com.careerlog.common.exception.BusinessException;
import com.careerlog.common.exception.ErrorCode;
import com.careerlog.tag.dto.TagResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TagService {

    private static final int SEARCH_LIMIT = 10;

    private final TagMapper tagMapper;

    public List<TagResponse> search(Long userId, String keyword) {
        String trimmed = keyword == null ? null : keyword.trim();
        return tagMapper.search(userId, trimmed, SEARCH_LIMIT).stream()
                .map(TagResponse::from)
                .toList();
    }

    @Transactional
    public void delete(Long userId, Long tagId) {
        if (tagMapper.delete(tagId, userId) == 0) {
            throw new BusinessException(ErrorCode.TAG_NOT_FOUND);
        }
    }
}
