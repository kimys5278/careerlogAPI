package com.careerlog.project;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Project {

    private Long id;
    private Long userId;
    private String name;
    private String description;
    private LocalDate startedOn;
    private LocalDate endedOn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Builder
    public Project(Long id, Long userId, String name, String description,
                   LocalDate startedOn, LocalDate endedOn) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.description = description;
        this.startedOn = startedOn;
        this.endedOn = endedOn;
    }
}
