package com.intern.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.intern.student.entity.Student_dto;
import com.intern.student.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	@Autowired
	StudentService ss;
	@PostMapping("/create")
	public ResponseEntity<Student_dto> create(@RequestBody Student_dto stud) {
		Student_dto student=ss.createStudent(stud);
		return new ResponseEntity<>(student,HttpStatus.CREATED);
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<Student_dto> update(@PathVariable Long id, @RequestBody Student_dto stud) {
		Student_dto student=ss.updateStudent(id, stud);
		return new ResponseEntity<>(student,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		ss.deleteStudent(id);
		return new ResponseEntity<>("deleted success",HttpStatus.OK);
	}
	@GetMapping("/get/{id}")
	public Student_dto getById(@PathVariable Long id) {
		return ss.getById(id);
	}
	@GetMapping("/getAll")
	public List<Student_dto> getAll() {
		List<Student_dto>list=ss.getAll();
		return list;
	}
}
