package com.ashlieernst.scoreCardsFF.repositories;


import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.ashlieernst.scoreCardsFF.models.ScoreCard;

public interface ScoreCardRepository extends CrudRepository<ScoreCard, Long> {
	
	List<ScoreCard> findAll();
	
	List<ScoreCard> findByEmployeeId(Long employeeId);
	
	@Query("SELECT s FROM ScoreCard s WHERE s.employee.id = :employeeId ORDER BY s.createdAt DESC")
	List<ScoreCard> findRecentScorecards(@Param("employeeId") Long employeeId, Pageable pageable);

	ScoreCard findTopByEmployeeIdAndSubmittedFalseOrderByCreatedAtDesc(Long employeeId);

	@Query("SELECT s FROM ScoreCard s JOIN FETCH s.employee WHERE s.submitted = false")
	List<ScoreCard> findBySubmittedFalseWithEmployee();

	List<ScoreCard> findBySubmittedFalse();
	
	List<ScoreCard> findByEmployeeIdAndSubmittedTrueOrderByCreatedAtDesc(Long employeeId);

}
