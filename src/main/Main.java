package main;

import exception.StudentNotFoundException;
import model.Student;
import service.StudentService;

public class Main {
	
	public static void main(String[] args) {
		
		StudentService studentService = new StudentService();
		
		Student s1 = new Student (1, "Djordje", 26);
		Student s2 = new Student (2, "Marko", 25);
		
		studentService.addStudent(s1);
		studentService.addStudent(s2);
		
		
		System.out.println(studentService.getAllStudents());
		
		
		try {
			Student found = studentService.findById(10);
			System.out.println(found);
		} catch (StudentNotFoundException e) {
			System.out.println(e.getMessage());
		};
		
		
		
		
	}


}
