package com.careerlog.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record ProjectRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 500) String description,
        LocalDate startedOn,
        LocalDate endedOn
) {
}
