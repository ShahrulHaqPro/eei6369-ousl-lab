package lk.ousl.studentmanagement.service;

import lk.ousl.studentmanagement.dto.StudentRequest;
import lk.ousl.studentmanagement.dto.StudentResponse;
import lk.ousl.studentmanagement.entity.Student;
import lk.ousl.studentmanagement.exception.StudentNotFoundException;
import lk.ousl.studentmanagement.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentManagementApplicationTests {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void getStudentByIdReturnsStudentWhenFound() {
        Student student = new Student("Amal Perera", "Software Engineering");
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        StudentResponse result = studentService.getStudentById(1L);

        assertEquals("Amal Perera", result.name());
        assertEquals("Software Engineering", result.course());
    }

    @Test
    void getStudentByIdThrowsWhenStudentDoesNotExist() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class,
                () -> studentService.getStudentById(99L));
    }

    @Test
    void createStudentSavesTrimmedStudentData() {
        StudentRequest request = new StudentRequest("  Amal Perera  ", "  Computing  ");
        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        StudentResponse result = studentService.createStudent(request);

        assertEquals("Amal Perera", result.name());
        assertEquals("Computing", result.course());
        verify(studentRepository).save(any(Student.class));
    }
}
