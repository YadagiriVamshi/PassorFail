package com.example.demo.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.demo.Dto.RequestStudentdto;
import com.example.demo.Dto.ResponseStudentdto;
import com.example.demo.Exception.StudentNotFoundException;
import com.example.demo.Repository.StudentRepo;
import com.example.demo.entity.Student;

@Service
public class StudentImplements implements StudentService {

    @Autowired
    private StudentRepo repo;

    @Autowired
    private ModelMapper mapper;

    private static final Logger logger =
            LoggerFactory.getLogger(StudentImplements.class);

    @Override
    public ResponseStudentdto addStudent(RequestStudentdto dto) {

        logger.info("Adding Student");

        Student student = mapper.map(dto, Student.class);

        Student saved = repo.save(student);

        ResponseStudentdto response =
                mapper.map(saved, ResponseStudentdto.class);

        if (saved.getMarks() >= 35)
            response.setResult("PASS");
        else
            response.setResult("FAIL");

        return response;
    }

    @Override
    public ResponseStudentdto getStudentById(int id) {

        Student student = repo.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found"));

        return mapper.map(student, ResponseStudentdto.class);
    }

    @Override
    public List<ResponseStudentdto> getAllStudents() {

        logger.info("Fetching students");

        return repo.findAll()
                .stream()
                .map(s -> mapper.map(s, ResponseStudentdto.class))
                .collect(Collectors.toList());
    }
}