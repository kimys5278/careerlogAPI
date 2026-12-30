package com.careerlog.project;

import com.careerlog.common.exception.BusinessException;
import com.careerlog.common.exception.ErrorCode;
import com.careerlog.project.dto.ProjectRequest;
import com.careerlog.project.dto.ProjectResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProjectService {

    private final ProjectMapper projectMapper;

    public List<ProjectResponse> getProjects(Long userId) {
        return projectMapper.findAllByUserId(userId).stream()
                .map(ProjectResponse::from)
                .toList();
    }

    public ProjectResponse getProject(Long userId, Long projectId) {
        return ProjectResponse.from(findOwned(userId, projectId));
    }

    @Transactional
    public ProjectResponse create(Long userId, ProjectRequest request) {
        validatePeriod(request);
        String name = request.name().trim();
        if (projectMapper.existsByName(userId, name, null)) {
            throw new BusinessException(ErrorCode.DUPLICATE_PROJECT_NAME);
        }

        Project project = Project.builder()
                .userId(userId)
                .name(name)
                .description(request.description())
                .startedOn(request.startedOn())
                .endedOn(request.endedOn())
                .build();
        try {
            projectMapper.insert(project);
        } catch (DuplicateKeyException e) {
            // 동시에 같은 이름으로 두 번 요청한 경우 (DB UNIQUE 제약이 막아 줌)
            throw new BusinessException(ErrorCode.DUPLICATE_PROJECT_NAME);
        }
        return ProjectResponse.from(findOwned(userId, project.getId()));
    }

    @Transactional
    public ProjectResponse update(Long userId, Long projectId, ProjectRequest request) {
        findOwned(userId, projectId);
        validatePeriod(request);
        String name = request.name().trim();
        if (projectMapper.existsByName(userId, name, projectId)) {
            throw new BusinessException(ErrorCode.DUPLICATE_PROJECT_NAME);
        }

        projectMapper.update(Project.builder()
                .id(projectId)
                .userId(userId)
                .name(name)
                .description(request.description())
                .startedOn(request.startedOn())
                .endedOn(request.endedOn())
                .build());
        return ProjectResponse.from(findOwned(userId, projectId));
    }

    @Transactional
    public void delete(Long userId, Long projectId) {
        if (projectMapper.delete(projectId, userId) == 0) {
            throw new BusinessException(ErrorCode.PROJECT_NOT_FOUND);
        }
    }

    private Project findOwned(Long userId, Long projectId) {
        return projectMapper.findByIdAndUserId(projectId, userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.PROJECT_NOT_FOUND));
    }

    private void validatePeriod(ProjectRequest request) {
        if (request.startedOn() != null && request.endedOn() != null
                && request.endedOn().isBefore(request.startedOn())) {
            throw new BusinessException(ErrorCode.INVALID_PROJECT_PERIOD);
        }
    }
}
