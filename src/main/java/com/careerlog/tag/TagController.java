package com.careerlog.tag;

import com.careerlog.common.response.ApiResponse;
import com.careerlog.tag.dto.TagResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @GetMapping
    public ApiResponse<List<TagResponse>> search(@AuthenticationPrincipal Long userId,
                                                 @RequestParam(required = false) String keyword) {
        return ApiResponse.ok(tagService.search(userId, keyword));
    }

    @DeleteMapping("/{tagId}")
    public ApiResponse<Void> delete(@AuthenticationPrincipal Long userId,
                                    @PathVariable Long tagId) {
        tagService.delete(userId, tagId);
        return ApiResponse.ok();
    }
}
