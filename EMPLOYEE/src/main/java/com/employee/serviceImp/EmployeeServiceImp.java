package com.employee.serviceImp;

import java.util.List;
import java.util.Objects;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.employee.dto.EmployeeDto;
import com.employee.entity.Employee;
import com.employee.repo.EmployeeRepo;
import com.employee.service.EmployeeService;

@Service
public class EmployeeServiceImp implements EmployeeService {
	
	private final EmployeeRepo employeeRepo;
	private final ModelMapper modelMapper;


	public EmployeeServiceImp(EmployeeRepo employeeRepo, ModelMapper modelMapper) {
		super();
		this.employeeRepo = employeeRepo;
		this.modelMapper = modelMapper;
	}

	@Override
	public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
		if(employeeDto.getId() != null) {
			throw new RuntimeException("Employee Already exist");
		}
		Employee entity = modelMapper.map(employeeDto, Employee.class);
		Employee saveEntity = employeeRepo.save(entity);
		return modelMapper.map(saveEntity, EmployeeDto.class);
	}

	@Override
	public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
		if(id == null || employeeDto.getId() == null) {
			throw new RuntimeException("Invalid Id");
		}
		if(!Objects.equals(id, employeeDto.getId())) {
			throw new RuntimeException("Id Mismatch");
		}
		Employee entity = modelMapper.map(employeeDto, Employee.class);
		Employee updateEntity = employeeRepo.save(entity);
		return modelMapper.map(updateEntity, EmployeeDto.class);
		
	}

	@Override
	public void deleteEmployee(Long id) {
		Employee employee = employeeRepo.findById(id).orElseThrow(()->new RuntimeException("Employee not Found"));
		employeeRepo.delete(employee);
	}

	@Override
	public EmployeeDto getSingleEmployee(Long id) {
		Employee employee = employeeRepo.findById(id).orElseThrow(()-> new RuntimeException("Employee not Found"));
		return modelMapper.map(employee, EmployeeDto.class);
	}

	@Override
	public List<EmployeeDto> getAllEmployees() {
		List<Employee> employees = employeeRepo.findAll();
		return employees.stream().map(emp -> modelMapper.map(employees, EmployeeDto.class)).toList();
	}
	
	

	
}
