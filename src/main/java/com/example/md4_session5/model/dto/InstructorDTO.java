package com.example.md4_session5.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class InstructorDTO {
    private String name;
    private String email;
    private Long departmentId;
}
