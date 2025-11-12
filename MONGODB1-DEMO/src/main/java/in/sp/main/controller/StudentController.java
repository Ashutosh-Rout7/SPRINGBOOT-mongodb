package in.sp.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entity.Student;
import in.sp.main.repository.StudentRepository;

@RestController
@RequestMapping("/student")
public class StudentController 
{
	@Autowired
	private StudentRepository stdrepo;
	
   @PostMapping("/add")
  public ResponseEntity<?> addstudent(@RequestBody Student student)
  {
	Student std=this.stdrepo.save(student);
	return ResponseEntity.ok(std);
  }
   
   @GetMapping("/get")
   public ResponseEntity<?> getstudent()
   {
 	return ResponseEntity.ok(this.stdrepo.findAll());
   }
}
