package com.ashlieernst.scoreCardsFF.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import com.ashlieernst.scoreCardsFF.models.Employee;
import com.ashlieernst.scoreCardsFF.repositories.EmployeeRepository;

@Service
public class EmployeeService {
	
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	public List<Employee>getAllEmployees(){
		return employeeRepository.findAll();
	}
	
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}
	
	
	public Employee getOneEmployee(Long id) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if(optionalEmployee.isEmpty()) {
        	return null;
        } 
            
            return optionalEmployee.get();
        
			}
	 public Employee findById(Long id) {
	        return employeeRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
	    }
	
	public void deleteEmployee(Long id) {
		employeeRepository.deleteById(id);
	}
	
	public Employee findByIdWithScorecard(Long id) {
        return employeeRepository.findByIdWithScorecard(id)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

	 public List <Employee> findAllWithScoreCards(Long id) {
	        return employeeRepository.findAllWithScorecards();
	    }
	

	 public List <Employee> findAllWithQualitatives(Long id) {
	        return employeeRepository.findAllWithQualitative();
	    }
	 
	 public Employee findByIdWithQualitatives(Long id) {
		    return employeeRepository.findByIdWithQualitatives(id)
		        .orElseThrow(() -> new RuntimeException("Employee not found"));
		}

	 public Employee findByIdWithScorecards(Long id) {
		   return employeeRepository.findByIdWithScorecardsAndQualitatives(id)
		       .orElseThrow(() -> new RuntimeException("Employee not found"));
		}
	 
	 public List<Employee> findByTerminatedFalse() {
	        return employeeRepository.findByTerminatedFalse();
	    }
	 
	 public List<Employee> findByTerminatedTrue() {
	        return employeeRepository.findByTerminatedTrue();
	    }
	 
	 public List<Employee> getTerminatedEmployees() {
	        return employeeRepository.findByTerminatedTrue();
	    }


}
