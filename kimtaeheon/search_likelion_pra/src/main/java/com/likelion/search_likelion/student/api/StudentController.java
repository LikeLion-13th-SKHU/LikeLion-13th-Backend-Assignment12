package com.likelion.search_likelion.student.api;

import com.likelion.search_likelion.exception.Response;
import com.likelion.search_likelion.exception.status.SuccessStatus;
import com.likelion.search_likelion.student.api.dto.request.StudentSaveReqDto;
import com.likelion.search_likelion.student.api.dto.response.StudentInfoResDto;
import com.likelion.search_likelion.student.api.dto.response.StudentPageResDto;
import com.likelion.search_likelion.student.application.StudentService;
import com.likelion.search_likelion.student.domain.Major;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/save")
    public ResponseEntity<Response<Long>> studentSave(@Valid @RequestBody StudentSaveReqDto studentSaveReqDto) {
        Long studentId = studentService.studentSave(studentSaveReqDto);
        Response<Long> response = Response.success(SuccessStatus.STUDENT_CREATED, studentId);
        return ResponseEntity.status(SuccessStatus.STUDENT_CREATED.getStatus()).body(response);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<Response<StudentInfoResDto>> studentFindById(@PathVariable Long studentId) {
        StudentInfoResDto studentInfo = studentService.getStudentById(studentId);
        Response<StudentInfoResDto> response = Response.success(SuccessStatus.STUDENT_SUCCESS, studentInfo);
        return ResponseEntity.status(SuccessStatus.STUDENT_SUCCESS.getStatus()).body(response);
    }

    @GetMapping
    public ResponseEntity<Response<StudentPageResDto>> studentFindAll(@RequestParam(required = false) String keyword,
                                                                      @RequestParam(required = false) String major,
                                                                      @PageableDefault(size = 10, sort = "id", direction = Direction.DESC) Pageable pageable) {

        Major majorEnum = Major.from(major);
        StudentPageResDto studentPageResDto = studentService.searchStudents(keyword, majorEnum, pageable);

        Response<StudentPageResDto> response = Response.success(SuccessStatus.STUDENT_SUCCESS, studentPageResDto);
        return ResponseEntity.status(SuccessStatus.STUDENT_SUCCESS.getStatus()).body(response);
    }
}
