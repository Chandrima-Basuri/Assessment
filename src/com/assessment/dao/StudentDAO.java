package com.assessment.dao;

import com.assessment.model.*;
import java.util.List;

public interface StudentDAO {
	void addStudent(Student student) throws Exception;

	List<Student> getAllStudents() throws Exception;

	void updateStudent(Student student) throws Exception;

	void deleteStudent(int id) throws Exception;
}
