package com.example.md4_session5.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class EnrollmentDTO {
    private Long id;
    private Long studentId;
    private Long courseId;
}
