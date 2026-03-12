package com.example.demo.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseStudentdto {
	private int id;
	private String name;
	private String subject;
	private int marks;
	private String result;

}
