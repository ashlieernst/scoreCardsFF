package com.ashlieernst.scoreCardsFF.services;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.ashlieernst.scoreCardsFF.models.Qualitative;
import com.ashlieernst.scoreCardsFF.models.ScoreCard;
import com.ashlieernst.scoreCardsFF.repositories.QualitativeRepository;

@Service
public class QualitativeService {
	
	@Autowired
	private QualitativeRepository qualRepository;
	
	
	public List<Qualitative> getAll() {
		return qualRepository.findAll();
	}
	
	public Qualitative createQualitative(Qualitative qualitative, BindingResult result)
	{
		return qualRepository.save(qualitative);
	}
	
	public Qualitative getOneQualitative(Long id) {
		Optional<Qualitative>exists = qualRepository.findById(id);
		return exists.get();
	}
	
	public Set<Qualitative> findByEmployeeId(Long employeeId) {
	    return qualRepository.findByEmployee_Id(employeeId);
	}
	
	public void updateQualitative(Long id, Qualitative updated) {
	    Qualitative existing = qualRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("qualitative not found"));

	    existing.setQuarter(updated.getQuarter());
	    existing.setCommunicationReliability(updated.getCommunicationReliability());
	    existing.setConsistencyOfProtocols(updated.getConsistencyOfProtocols());
	    existing.setDeliverWow(updated.getDeliverWow());
	    existing.setEducationTraining(updated.getEducationTraining());
	    existing.setAttitudeConfidenceDressCode(updated.getAttitudeConfidenceDressCode());
	    existing.setSanitation(updated.getSanitation());
	    existing.setAreasOfStrength(updated.getAreasOfStrength());
	    existing.setAreasToStrive(updated.getAreasToStrive());
	    
	    existing.setScore(updated.getScore());
	    
	    if (updated.getNewPay() != null) {
	        existing.setNewPay(updated.getNewPay());
	    }
	

	    qualRepository.save(existing);
	}
	
	public void deleteQualitative(Long id) {
        qualRepository.deleteById(id);
    }

}
