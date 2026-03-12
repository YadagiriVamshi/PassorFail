package com.example.demo.Service;

import java.util.List;

import com.example.demo.Dto.RequestStudentdto;
import com.example.demo.Dto.ResponseStudentdto;

public interface StudentService {
	ResponseStudentdto addStudent(RequestStudentdto dto);
	ResponseStudentdto getStudentById(int id);
	List<ResponseStudentdto> getAllStudents();

}
