package com.likelion.search_likelion.student.application;

import com.likelion.search_likelion.exception.CustomException;
import com.likelion.search_likelion.exception.status.ErrorStatus;
import com.likelion.search_likelion.global.api.dto.response.PaginationDto;
import com.likelion.search_likelion.student.api.dto.request.StudentSaveReqDto;
import com.likelion.search_likelion.student.api.dto.response.StudentInfoResDto;
import com.likelion.search_likelion.student.api.dto.response.StudentPageResDto;
import com.likelion.search_likelion.student.api.dto.response.StudentSummaryResDto;
import com.likelion.search_likelion.student.domain.Major;
import com.likelion.search_likelion.student.domain.repository.StudentRepository;
import com.likelion.search_likelion.student.domain.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository studentRepository;

    @Transactional
    public Long studentSave(StudentSaveReqDto studentSaveReqDto) {
        Student student = studentSaveReqDto.toEntity();
        Student savedStudent = studentRepository.save(student);
        return savedStudent.getId();
    }

    public StudentInfoResDto getStudentById(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new CustomException(ErrorStatus.STUDENT_NOT_FOUND));
        return StudentInfoResDto.from(student);
    }

    public StudentPageResDto searchStudents(String keyword, Major major, Pageable pageable) {
        Page<Student> students = studentRepository.searchStudents(keyword, major, pageable);
        Page<StudentSummaryResDto> studentPage = students.map(StudentSummaryResDto::from);

        PaginationDto paginationDto = new PaginationDto(
                studentPage.getNumber() + 1,
                studentPage.getTotalPages(),
                studentPage.getTotalElements(),
                studentPage.getSize()
        );

        return new StudentPageResDto(studentPage.getContent(), paginationDto);
    }
}
