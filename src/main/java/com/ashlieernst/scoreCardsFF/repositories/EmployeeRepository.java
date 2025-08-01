package com.ashlieernst.scoreCardsFF.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.ashlieernst.scoreCardsFF.models.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Long> {
	
	Optional<Employee> findByFirstNameAndLastName(String firstName, String lastName);

	
	public List<Employee>findAll();
	
	@Query("SELECT e FROM Employee e LEFT JOIN FETCH e.scorecards")
	List<Employee> findAllWithScorecards();

	@Query("SELECT e FROM Employee e LEFT JOIN FETCH e.scorecards WHERE e.id = :id")
	Optional<Employee> findByIdWithScorecard(@Param("id") Long id);
	
	@Query("SELECT e FROM Employee e LEFT JOIN FETCH e.qualitatives")
	List<Employee> findAllWithQualitative();
	
	@Query("SELECT e FROM Employee e LEFT JOIN FETCH e.qualitatives WHERE e.id = :id")
	Optional<Employee> findByIdWithQualitatives(@Param("id") Long id);

	@Query("SELECT e FROM Employee e LEFT JOIN FETCH e.scorecards LEFT JOIN FETCH e.qualitatives WHERE e.id = :id")
	Optional<Employee> findByIdWithScorecardsAndQualitatives(@Param("id") Long id);
	
	List<Employee> findByTerminatedFalse();
    List<Employee> findByTerminatedTrue();
	
    Optional<Employee> findByFirstNameIgnoreCaseAndLastNameIgnoreCaseAndLocationIgnoreCase(
    	    String firstName, String lastName, String location
    	);
}
