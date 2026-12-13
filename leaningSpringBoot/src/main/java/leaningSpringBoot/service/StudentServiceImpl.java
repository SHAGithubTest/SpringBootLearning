package leaningSpringBoot.service;

import leaningSpringBoot.dto.AddStudentDTP;
import leaningSpringBoot.dto.StdDTO;
import leaningSpringBoot.entity.Student;
import leaningSpringBoot.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.SecondaryRow;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StdDTO> getAllStudents() {

        List<StdDTO> students = studentRepository.findAll().
                stream().
                map(student -> new StdDTO(student.getId(), student.getName(), student.getEmail())).
                toList();
        return students;
    }

    @Override
    public StdDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with id: " + id));
        return  modelMapper.map(student, StdDTO.class);
    }

    @Override
    public StdDTO createNewStudent(AddStudentDTP addStudentDTP) {
        Student  newStudent = modelMapper.map(addStudentDTP, Student.class);
        Student savedStudent = studentRepository.save(newStudent);
        return modelMapper.map(savedStudent, StdDTO.class);
    }

    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }


}
