package service;

import java.util.ArrayList;
import java.util.List;

import model.Student;

public class StudentService {
	List<Student> students = new ArrayList<>();
	
	public void addStudent(Student student) {
		students.add(student);
	}
	
	public List<Student> getAllStudents() {
		return students;
	}

	
	public Student findById(int id) {
		for (Student student : students) {
			if (student.getId() == id) {
				return student;
			}
		}
	
		return null;
	
	}


	public void deleteStudnet(int id) {
		students.removeIf(student -> student.getId() == id);
	}
	
	
}
