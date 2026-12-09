package lk.ousl.studentmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record StudentRequest(
        @NotBlank(message = "Student name is required")
        @Size(max = 120, message = "Student name must not exceed 120 characters")
        String name,

        @NotBlank(message = "Course is required")
        @Size(max = 120, message = "Course must not exceed 120 characters")
        String course
) {
}
