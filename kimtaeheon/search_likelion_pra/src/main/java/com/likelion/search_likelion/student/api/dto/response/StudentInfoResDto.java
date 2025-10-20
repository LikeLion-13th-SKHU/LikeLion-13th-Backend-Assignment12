package com.likelion.search_likelion.student.api.dto.response;

import com.likelion.search_likelion.student.domain.Major;
import com.likelion.search_likelion.student.domain.Student;
import lombok.Builder;

@Builder
public record StudentInfoResDto(
        Long id,
        String name,
        Major major
) {
    public static StudentInfoResDto from(Student student) {
        return StudentInfoResDto.builder()
                .id(student.getId())
                .name(student.getName())
                .major(student.getMajor())
                .build();
    }
}
