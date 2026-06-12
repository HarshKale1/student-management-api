package com.intern.student.service;

import java.util.List;
import java.util.Objects;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.intern.student.entity.Student;
import com.intern.student.entity.Student_dto;
import com.intern.student.exceptionhandler.BadRequestTypeException;
import com.intern.student.exceptionhandler.NullPointerException;

import com.intern.student.repo.StudentRepository;

@Service
public class StudentService {
	@Autowired
	StudentRepository repo;
	@Autowired
	ModelMapper mm;
	public Student_dto createStudent(Student_dto student) {
		if(student.getId()!=null) {
			throw new NullPointerException("Id is null",HttpStatus.NOT_FOUND);
		}
		Student stud=mm.map(student, Student.class);
		Student st=repo.save(stud);
		return mm.map(st, Student_dto.class);
	}
	public Student_dto updateStudent(Long id,Student_dto std) {
		if(id==null || std.getId()==null) {
			throw new NullPointerException("Id is null",HttpStatus.NOT_FOUND);
		}
		if(!Objects.equals(id,std.getId())) {
			throw new BadRequestTypeException("Bad Request",HttpStatus.BAD_REQUEST);
		}
		Student stud=mm.map(std, Student.class);
		Student s=repo.save(stud);
		return mm.map(s, Student_dto.class);
	}
	public void deleteStudent(Long id) {
		if(id==null) {
			throw new NullPointerException("Id is null",HttpStatus.NOT_FOUND);
		}
		Student stud=repo.findById(id).orElse(null);
		repo.delete(stud);
	}
	public Student_dto getById(Long id) {
		if(id==null) {
			throw new NullPointerException("Id is null",HttpStatus.NOT_FOUND);
		}
		Student stud=repo.findById(id).orElse(null);
		return mm.map(stud, Student_dto.class);
	}
	public List<Student_dto>getAll(){
		List<Student>list=repo.findAll();
		return list.stream().map(e->mm.map(e, Student_dto.class)).toList();
	}
}
