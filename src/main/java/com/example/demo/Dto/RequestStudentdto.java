package com.example.demo.Dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestStudentdto {
	@NotNull(message="name cannot be null")
	@Size(min=2,max=50)
	private String name;
	@NotNull(message="subject cannot be null")
	private String subject;
	@NotNull(message="marks required")
	private int marks;

}
