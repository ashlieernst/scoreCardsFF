package com.ashlieernst.scoreCardsFF.services;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.ashlieernst.scoreCardsFF.models.ScoreCard;
import com.ashlieernst.scoreCardsFF.repositories.ScoreCardRepository;

@Service
public class ScoreCardService {
	
	@Autowired
	private ScoreCardRepository scorecardRepository;
	
	public List<ScoreCard> getAll() {
		return scorecardRepository.findAll();
	}
	
	public ScoreCard createScoreCard(ScoreCard scorecard, BindingResult result)
	{
		return scorecardRepository.save(scorecard);
	}
	
	public List<ScoreCard> saveAllScoreCards(List<ScoreCard> scoreCards) {
	    Iterable <ScoreCard> savedIterable = scorecardRepository.saveAll(scoreCards);
	    List<ScoreCard> savedScoreCards = new ArrayList<>();
	    savedIterable.forEach(savedScoreCards::add);
	    return savedScoreCards;
	}

	public ScoreCard getOneScoreCard(Long id) {
		Optional<ScoreCard>exists = scorecardRepository.findById(id);
		
		if(exists.isEmpty()) {
			
			return null;
        }
		return exists.get();
	}
	
	public List<ScoreCard> findByEmployeeId(Long employeeId) {
	    return scorecardRepository.findByEmployeeId(employeeId);
	}
	
	//edit
	public void updateScoreCard(Long id, ScoreCard updated) {
	    ScoreCard existing = scorecardRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("ScoreCard not found"));

	    existing.setQuarter(updated.getQuarter());
	    existing.setUtilization(updated.getUtilization());
	    existing.setSpecificRequests(updated.getSpecificRequests());
	    existing.setProductRetail(updated.getProductRetail());
	    existing.setAverageTicket(updated.getAverageTicket());
	    existing.setTotalMembers(updated.getTotalMembers());
	    existing.setUtilPoints(updated.getUtilPoints());
	    existing.setRequestPoints(updated.getRequestPoints());
	    existing.setProductPoints(updated.getProductPoints());
	    existing.setAvgTicketPoints(updated.getAvgTicketPoints());
	    existing.setQualPoints(updated.getQualPoints());
	    existing.setTotalPoints(updated.getTotalPoints());
	  
	    scorecardRepository.save(existing);
	}
	
	//delete
	public void deleteScorecard(Long id) {
        scorecardRepository.deleteById(id);
    }
	// Get last N scorecards for an employee
	public List<ScoreCard> getRecentScorecards(Long employeeId, int count) {
	    return scorecardRepository.findRecentScorecards(employeeId, PageRequest.of(0, count));
	}

	public Map<String, Double> calculateAverages(Long employeeId, int count) {
	    List<ScoreCard> recent = getRecentScorecards(employeeId, 4);
	    
	    double avgUtilization = round(recent.stream()
	        .mapToDouble(ScoreCard::getUtilization)
	        .average()
	        .orElse(0.0));

	    double avgSpecificRequests = round(recent.stream()
	        .mapToDouble(ScoreCard::getSpecificRequests)
	        .average()
	        .orElse(0.0));

	    double avgProductRetail = round(recent.stream()
	        .mapToDouble(ScoreCard::getProductRetail)
	        .average()
	        .orElse(0.0));

	    double avgTicket = round(recent.stream()
	        .mapToDouble(ScoreCard::getAverageTicket)
	        .average()
	        .orElse(0.0));
	    
	    int totalMembersSum = recent.stream()
	    	    .mapToInt(score -> score.getTotalMembers() != null ? score.getTotalMembers() : 0)
	    	    .sum();
	    
	    int avgUtilPoints = (int) Math.round(
	    	    recent.stream()
	    	        .mapToInt(ScoreCard::getUtilPoints)
	    	        .average()
	    	        .orElse(0.0));
	    
	    int avgRequestPoints = (int) Math.round(
	    	    recent.stream()
	    	        .mapToInt(ScoreCard::getRequestPoints)
	    	        .average()
	    	        .orElse(0.0));
	    
	    int avgProductPoints = (int) Math.round(
	    	    recent.stream()
	    	        .mapToInt(ScoreCard::getProductPoints)
	    	        .average()
	    	        .orElse(0.0));
	    
	    int avgTicketPoints = (int) Math.round(
	    	    recent.stream()
	    	        .mapToInt(ScoreCard::getAvgTicketPoints)
	    	        .average()
	    	        .orElse(0.0));
	    
	    int avgQualPoints = (int) Math.round(
	    	    recent.stream()
	    	        .mapToInt(ScoreCard::getQualPoints)
	    	        .average()
	    	        .orElse(0.0));
	    
	    int avgTotalPoints = (int) Math.round(
	    	    recent.stream()
	    	        .mapToInt(ScoreCard::getTotalPoints)
	    	        .average()
	    	        .orElse(0.0));
	    
	    double avgCommCalc = roundUpToNextHalf(
	    	    recent.stream()
	    	        .mapToDouble(ScoreCard::getCommCalc)
	    	        .average()
	    	        .orElse(0.0)
	    	);

	    Map<String, Double> averages = new HashMap<>();
	    averages.put("avgUtilization", avgUtilization);
	    averages.put("avgSpecificRequests", avgSpecificRequests);
	    averages.put("avgProductRetail", avgProductRetail);
	    averages.put("avgTicket", avgTicket);
	    averages.put("avgTotalMembers", (double) totalMembersSum);
	    averages.put("avgUtilPoints", (double) avgUtilPoints);
	    averages.put("avgRequestPoints", (double) avgRequestPoints);
	    averages.put("avgProductPoints", (double) avgProductPoints);
	    averages.put("avgTicketPoints", (double) avgTicketPoints);
	    averages.put("avgQualPoints", (double) avgQualPoints);
	    averages.put("avgTotalPoints", (double) avgTotalPoints);
	    averages.put("avgCommCalc", avgCommCalc);

	    return averages;
	}

	// Helper to round to 1 decimal place
	private double round(double value) {
	    return Math.round(value * 10.0) / 10.0;
	}
	
    public static double roundToWhole(double value) {
        return Math.round(value); // 0 decimal places
    }
	
    public static double roundToNearestHalf(double value) {
        return Math.round(value * 2) / 2.0;
    }

    public static double roundUpToNearestQuarter(double value) {
        double multiplier = 4.0;
        return Math.ceil(value * multiplier) / multiplier;
    }
    
    public static double forceRoundUpToNextQuarter(double value) {
        double base = Math.floor(value * 4) / 4.0;
        return base + 0.25;
    }
    public static double roundUpToNextHalf(double value) {
        return Math.ceil(value * 2) / 2.0;
    }

}
