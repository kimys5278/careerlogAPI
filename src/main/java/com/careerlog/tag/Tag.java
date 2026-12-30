package com.careerlog.tag;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Tag {

    private Long id;
    private Long userId;
    private String name;
    private LocalDateTime createdAt;
}
