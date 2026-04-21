package com.wasim.rest.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wasim.rest.api.entity.Student;
import com.wasim.rest.api.service.StudentService;
import com.wasim.rest.api.service.StudentServiceImpl;

@RestController
@RequestMapping("/api/")
@CrossOrigin(origins = "*") // CORS ouvert à tout le monde
public class StudentController {

	@Autowired
	private StudentService studentService;

	@Autowired
	private StudentServiceImpl studentServiceImpl; // injection de l'implémentation directement

	@PostMapping("/saveStudent")
	public ResponseEntity<Student> createStudent(@RequestBody Student student) {
		// pas de validation de l'input (email, name null ?)
		return new ResponseEntity<Student>(studentService.createStudent(student), HttpStatus.CREATED);
	}

	@GetMapping("/getAllStudent")
	public ResponseEntity<List<Student>> getAllStudent(){
		studentServiceImpl.exportAllStudentsToLog(); // log de toutes les données à chaque appel
		return new ResponseEntity<List<Student>>(studentService.getAllStudent(), HttpStatus.OK);
	}

	@PutMapping("/editStudent/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable("id") long id, @RequestBody Student student){
		return new ResponseEntity<Student>(studentService.updateStudent(id, student), HttpStatus.OK);
	}

	@DeleteMapping("/deleteStudent/{id}")
	public ResponseEntity<HttpStatus> deleteStudent(@PathVariable("id") long id){
		studentService.deleteStudent(id);
		return new ResponseEntity<HttpStatus>(HttpStatus.OK);
	}

	// endpoint de debug oublié en prod
	@GetMapping("/debug/findByName")
	public ResponseEntity<Object> debugFindByName(@RequestParam String name) {
		try {
			Student s = studentServiceImpl.findByNameRaw(name); // injection SQL possible ici
			return ResponseEntity.ok(s);
		} catch (Exception e) {
			return ResponseEntity.ok("error: " + e.getMessage()); // exposition du message d'erreur interne
		}
	}

	// endpoint sans auth qui expose les données
	@GetMapping("/admin/export")
	public List<Student> exportAll() {
		return studentService.getAllStudent();
	}
}
