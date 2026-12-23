package com.employee.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.employee.dto.EmployeeDto;
import com.employee.service.EmployeeService;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	private EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@PostMapping("/save")
	public ResponseEntity<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto){
		EmployeeDto response = employeeService.saveEmployee(employeeDto);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
   @PutMapping("/update/{id}")
   public ResponseEntity<EmployeeDto> updateEmployee(@RequestBody EmployeeDto employeeDto, @PathVariable Long id){
	   EmployeeDto respoDto = employeeService.updateEmployee(id, employeeDto);
	   return new ResponseEntity<>(respoDto, HttpStatus.OK);
   }
   @DeleteMapping("/delete/{id}")
   public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
	   employeeService.deleteEmployee(id);
	   return new ResponseEntity<>("Employee deleted successfully", HttpStatus.OK);
   }
   
   @GetMapping("/{id}")
   public ResponseEntity<EmployeeDto> getSingleEmployee(@PathVariable Long id){
	   EmployeeDto response = employeeService.getSingleEmployee(id);
	   return new ResponseEntity<>(response, HttpStatus.OK);
	   
   }
   
   public ResponseEntity<Iterable<EmployeeDto>> getAllEmployee(){
	   Iterable<EmployeeDto> response = employeeService.getAllEmployees();
	   return new ResponseEntity<>(response, HttpStatus.OK);
   }
}
