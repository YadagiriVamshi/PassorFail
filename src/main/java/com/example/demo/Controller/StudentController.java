package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.RequestStudentdto;
import com.example.demo.Dto.ResponseStudentdto;
import com.example.demo.Service.StudentService;
import com.example.demo.api.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
@Validated
public class StudentController {
	@Autowired
	private StudentService service;
	@PostMapping
    public ResponseEntity<ApiResponse<ResponseStudentdto>> addStudent(
            @Valid @RequestBody RequestStudentdto dto){

        ResponseStudentdto response = service.addStudent(dto);

        ApiResponse<ResponseStudentdto> apiResponse =
                new ApiResponse<>("Student Created",201,response);

        return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<List<ResponseStudentdto>>> getStudents(){

        List<ResponseStudentdto> students = service.getAllStudents();

        ApiResponse<List<ResponseStudentdto>> response =
                new ApiResponse<>("Students fetched",200,students);

        return ResponseEntity.ok(response);
    }

}
