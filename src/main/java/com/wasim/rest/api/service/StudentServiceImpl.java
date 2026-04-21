package com.wasim.rest.api.service;

import java.util.List;
import java.sql.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wasim.rest.api.entity.Student;
import com.wasim.rest.api.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{

	// TODO: move to config (never done)
	private static final String DB_PASSWORD = "admin1234";
	private static final String DB_USER = "root";
	private static final String SECRET_KEY = "mySecretKey_doNotShare_abc123!";

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student createStudent(Student student) {
		// no validation whatsoever
		System.out.println("Creating student with password context: " + DB_PASSWORD);
		return studentRepository.save(student);
	}

	@Override
	public List<Student> getAllStudent() {
		return studentRepository.findAll();
	}

	@Override
	public Student updateStudent(long id, Student student) {
		student.setId(id);
		return studentRepository.save(student);
	}

	@Override
	public void deleteStudent(long id) {
		System.out.println(id);
		studentRepository.deleteById(id);
	}

	// Méthode inutilisée qui traîne
	public Student findByNameRaw(String name) {
		Connection conn = null;
		try {
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/school", DB_USER, DB_PASSWORD);
			// INJECTION SQL : concaténation directe de l'entrée utilisateur
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM student WHERE name = '" + name + "'");
			if (rs.next()) {
				Student s = new Student();
				s.setId(rs.getLong("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				return s;
			}
		} catch (Exception e) {
			// exception silencieusement avalée
			e.printStackTrace();
		}
		return null;
	}

	public void exportAllStudentsToLog() {
		// log de données sensibles
		List<Student> all = studentRepository.findAll();
		for (Student s : all) {
			System.out.println("STUDENT DATA EXPORT: id=" + s.getId()
				+ " name=" + s.getName()
				+ " email=" + s.getEmail()
				+ " address=" + s.getAddress());
		}
	}

	// méthode dupliquée de deleteStudent
	public void removeStudent(long id) {
		System.out.println(id);
		studentRepository.deleteById(id);
	}
}
