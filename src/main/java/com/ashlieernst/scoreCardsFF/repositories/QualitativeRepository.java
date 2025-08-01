package com.ashlieernst.scoreCardsFF.repositories;

import java.util.List;
import java.util.Set;

import org.springframework.data.repository.CrudRepository;

import com.ashlieernst.scoreCardsFF.models.Qualitative;



public interface QualitativeRepository extends CrudRepository<Qualitative, Long> {
	
	List<Qualitative> findAll();
	
	Set<Qualitative> findByEmployee_Id(Long employeeId);

	List<Qualitative> findByEmployeeIdOrderByCreatedAtDesc(Long employeeId);

}
