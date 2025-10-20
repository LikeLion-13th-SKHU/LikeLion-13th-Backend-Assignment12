package com.likelion.search_likelion.student.api.dto.request;

import com.likelion.search_likelion.student.domain.Major;
import com.likelion.search_likelion.student.domain.Student;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StudentSaveReqDto(
        @NotBlank(message = "이름은 필수입니다.")
        String name,

        @NotNull(message = "전공은 필수입니다.")
        Major major
) {
    public Student toEntity() {
        return Student.builder()
                .name(name)
                .major(major)
                .build();
    }
}
