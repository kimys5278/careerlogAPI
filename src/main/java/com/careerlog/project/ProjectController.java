package com.careerlog.project;

import com.careerlog.common.response.ApiResponse;
import com.careerlog.project.dto.ProjectRequest;
import com.careerlog.project.dto.ProjectResponse;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    public ApiResponse<List<ProjectResponse>> getProjects(@AuthenticationPrincipal Long userId) {
        return ApiResponse.ok(projectService.getProjects(userId));
    }

    @GetMapping("/{projectId}")
    public ApiResponse<ProjectResponse> getProject(@AuthenticationPrincipal Long userId,
                                                   @PathVariable Long projectId) {
        return ApiResponse.ok(projectService.getProject(userId, projectId));
    }

    @PostMapping
    public ApiResponse<ProjectResponse> create(@AuthenticationPrincipal Long userId,
                                               @RequestBody @Valid ProjectRequest request) {
        return ApiResponse.ok(projectService.create(userId, request));
    }

    @PutMapping("/{projectId}")
    public ApiResponse<ProjectResponse> update(@AuthenticationPrincipal Long userId,
                                               @PathVariable Long projectId,
                                               @RequestBody @Valid ProjectRequest request) {
        return ApiResponse.ok(projectService.update(userId, projectId, request));
    }

    @DeleteMapping("/{projectId}")
    public ApiResponse<Void> delete(@AuthenticationPrincipal Long userId,
                                    @PathVariable Long projectId) {
        projectService.delete(userId, projectId);
        return ApiResponse.ok();
    }
}
