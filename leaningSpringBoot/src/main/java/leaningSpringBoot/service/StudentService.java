package leaningSpringBoot.service;

import leaningSpringBoot.dto.AddStudentDTP;
import leaningSpringBoot.dto.StdDTO;

import java.util.List;

public interface StudentService {

    List<StdDTO> getAllStudents();

    StdDTO getStudentById(Long id);

    StdDTO createNewStudent(AddStudentDTP addStudentDTP);

    void deleteStudent(Long id);
}
