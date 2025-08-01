package com.ashlieernst.scoreCardsFF.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ashlieernst.scoreCardsFF.models.Employee;
import com.ashlieernst.scoreCardsFF.models.Qualitative;
import com.ashlieernst.scoreCardsFF.models.ScoreCard;
import com.ashlieernst.scoreCardsFF.repositories.EmployeeRepository;
import com.ashlieernst.scoreCardsFF.repositories.QualitativeRepository;
import com.ashlieernst.scoreCardsFF.repositories.ScoreCardRepository;
import com.ashlieernst.scoreCardsFF.services.EmployeeService;
import com.ashlieernst.scoreCardsFF.services.QualitativeService;
import com.ashlieernst.scoreCardsFF.services.ScoreCardService;
import com.ashlieernst.scoreCardsFF.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Controller
public class ScorecardController {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private ScoreCardRepository scorecardRepository;
	
	@Autowired
	private QualitativeRepository qualRepository;
	
	@Autowired
	private EmployeeService employeeService;
	
	@Autowired 
	private ScoreCardService scorecardService;
	
	@Autowired 
	private QualitativeService qualitativeService;
	
	@Autowired
	private UserService userService;
	
	
	@GetMapping("/new/scorecard")
	public String newScoreCard(@RequestParam("employee_id") Long id, Model model, HttpSession session) {
	    Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }

	    Employee employee = employeeService.getOneEmployee(id);

	    ScoreCard pending = scorecardRepository.findTopByEmployeeIdAndSubmittedFalseOrderByCreatedAtDesc(id);

	    if (pending != null) {
	        model.addAttribute("scoreCard", pending);
	    } else {
	        ScoreCard blank = new ScoreCard();
	        blank.setEmployee(employee);
	        model.addAttribute("scoreCard", blank);
	    }

	    model.addAttribute("employee", employee);
	    return "newScoreCard"; 
	}

	@PostMapping("/new/scorecard")
	@Transactional
	public String newScoreCard(
	    @Valid @ModelAttribute("scoreCard") ScoreCard scorecard,
	    BindingResult result,
	    HttpSession session,
	    Model model
	) {
		if (scorecard.getEmployee() == null) {
		    result.rejectValue("employee", "error.scoreCard", "Employee is required.");
		    return "newScoreCard"; // or your form view
		}
		 if (result.hasErrors()) {
		        if (scorecard.getEmployee() != null && scorecard.getEmployee().getId() != null) {
		            Employee employee = employeeRepository.findById(scorecard.getEmployee().getId())
		                .orElse(null);
		            model.addAttribute("employee", employee);
		        }
		        return "newScoreCard";
		    }

		    Long employeeId = scorecard.getEmployee().getId();

	    ScoreCard existing = scorecardRepository
	        .findTopByEmployeeIdAndSubmittedFalseOrderByCreatedAtDesc(employeeId);

	    if (existing != null) {
	        scorecard.setId(existing.getId()); 
	    }

	    Employee employee = employeeRepository.findById(employeeId)
	        .orElseThrow(() -> new RuntimeException("Employee not found"));

	    Double ticket = scorecard.getAverageTicket();
	    if (ticket != null) {
	        scorecard.setAverageTicket(Math.round(ticket * 10.0) / 10.0);
	    } else {
	        scorecard.setAvgTicketPoints(0); // fallback value if allowed
	    }

	    scorecard.setEmployee(employee);
	    scorecard.setSubmitted(true);
	    scorecardRepository.save(scorecard);

	    return "redirect:/employee/scorecard/" + employeeId;
	}

	
	//edit scorecard
	@GetMapping("/edit/scorecard/{id}")
	public String editScorecard(@PathVariable("id")Long id, Model model, HttpSession session) {
	    Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }
		
		ScoreCard scorecard = scorecardService.getOneScoreCard(id);
		 Employee employee = employeeRepository.findById(scorecard.getEmployee().getId())
			        .orElseThrow(() -> new RuntimeException("Employee not found"));
		model.addAttribute("scorecard",scorecard);
		model.addAttribute("employee", employee);
		
		return "editScoreCard";
	}
	
	@PostMapping("/scorecard/{id}/update")
	public String updateScorecard(@PathVariable("id") Long id,
	@ModelAttribute("scorecard") ScoreCard updatedScoreCard, BindingResult result,
	Model model){
		 if (result.hasErrors()) {
		  
		        Employee employee = employeeRepository.findById(updatedScoreCard.getEmployee().getId())
		                .orElseThrow(() -> new RuntimeException("Employee not found"));
		        model.addAttribute("employee", employee);
		        return "editScorecard";
		    }

		    scorecardService.updateScoreCard(id, updatedScoreCard);
		    return "redirect:/employee/scorecard/" + updatedScoreCard.getEmployee().getId();
		}
	
	
	@PostMapping("/delete/scorecard/{id}")
	public String deleteScorecard(@PathVariable("id") Long id) {
	    ScoreCard scorecard = scorecardService.getOneScoreCard(id);
	    if (scorecard == null || scorecard.getEmployee() == null) {
	        return "redirect:/employeeHome";
	    }
	    Long employeeId = scorecard.getEmployee().getId();
	    scorecardService.deleteScorecard(id);
	    return "redirect:/employee/scorecard/" + employeeId;
	}

	@GetMapping("/new/qualitative")	
	public String newQual(@RequestParam("employee_id") Long employeeId, Model model,
			HttpSession session){
	    Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }
		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new RuntimeException("Employee not found"));
		
		ScoreCard scoreCard = new ScoreCard();
		scoreCard.setEmployee(employee);
		
		Qualitative qualitative = new Qualitative();
		qualitative.setEmployee(employee);
		model.addAttribute("scoreCard", scoreCard);
		model.addAttribute("employee", employee);
		model.addAttribute("qualitative", qualitative);
		
		return "newQual";
	}
	
	@PostMapping("/new/qualitative")
	@Transactional
	public String newQualitative(@Valid @ModelAttribute("qualitative") Qualitative qualitative,
			BindingResult result, Model model)
			 {
		
		Long employeeId = qualitative.getEmployee().getId();
		
		if (result.hasErrors()) {
	        Employee employee = employeeRepository.findById(employeeId)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));
	        model.addAttribute("employee", employee);
	        
	        return "newQual";
	    }
		
		Employee employee = employeeRepository.findById(qualitative.getEmployee().getId())
	            .orElseThrow(() -> new RuntimeException("Employee not found"));
		
					qualitative.setEmployee(employee);
					qualRepository.save(qualitative);
					
					return "redirect:/employee/scorecard/" + employeeId;		
			 }
	
	@GetMapping("/edit/qualitative/{id}")
	public String editQualitative(@PathVariable("id")Long id, Model model, HttpSession session) {
	    Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }
		Qualitative qualitative = qualitativeService.getOneQualitative(id);
		Employee employee = employeeRepository.findById(qualitative.getEmployee().getId())
				 .orElseThrow(() -> new RuntimeException("Employee not found"));
		model.addAttribute("qualitative",qualitative);
		model.addAttribute("employee", employee);
		
		return "editQual";
	}
	@PostMapping("/qualitative/{id}/update")
	public String updateQualitative(@PathVariable("id") Long id,
	@ModelAttribute("qualitative") Qualitative updatedQualitative, BindingResult result,
	Model model){
		 if (result.hasErrors()) {
		  
		        Employee employee = employeeRepository.findById(updatedQualitative.getEmployee().getId())
		                .orElseThrow(() -> new RuntimeException("Employee not found"));
		        model.addAttribute("employee", employee);
		        return "editScorecard.jsp";
		    }

		    qualitativeService.updateQualitative(id, updatedQualitative);
		    return "redirect:/employee/scorecard/" + updatedQualitative.getEmployee().getId();
		}
	
	@PostMapping("/delete/qualitative/{id}")
	public String deleteQualitative(@PathVariable("id") Long id) {
	    Qualitative qualitative = qualitativeService.getOneQualitative(id);
	    
	    Long employeeId = qualitative.getEmployee().getId();
	    qualitativeService.deleteQualitative(id);
	    return "redirect:/employee/scorecard/" + employeeId;
	}

}