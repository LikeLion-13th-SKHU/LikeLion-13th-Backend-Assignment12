package com.likelion.search_likelion.student.api.dto.response;

import com.likelion.search_likelion.global.api.dto.response.PaginationDto;
import java.util.List;

public record StudentPageResDto(
        List<StudentSummaryResDto> students,
        PaginationDto pagination
) {
}
