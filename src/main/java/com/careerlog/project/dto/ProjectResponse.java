package com.careerlog.project.dto;

import com.careerlog.project.Project;
import java.time.LocalDate;

public record ProjectResponse(
        Long id,
        String name,
        String description,
        LocalDate startedOn,
        LocalDate endedOn
) {
    public static ProjectResponse from(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getStartedOn(),
                project.getEndedOn()
        );
    }
}
