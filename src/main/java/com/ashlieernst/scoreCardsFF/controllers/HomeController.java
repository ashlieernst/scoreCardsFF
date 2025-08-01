package com.ashlieernst.scoreCardsFF.controllers;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


import com.ashlieernst.scoreCardsFF.models.Employee;
import com.ashlieernst.scoreCardsFF.models.Login;
import com.ashlieernst.scoreCardsFF.models.Qualitative;
import com.ashlieernst.scoreCardsFF.models.ScoreCard;
import com.ashlieernst.scoreCardsFF.models.User;
import com.ashlieernst.scoreCardsFF.repositories.EmployeeRepository;
import com.ashlieernst.scoreCardsFF.repositories.QualitativeRepository;
import com.ashlieernst.scoreCardsFF.repositories.ScoreCardRepository;
import com.ashlieernst.scoreCardsFF.services.EmployeeService;
import com.ashlieernst.scoreCardsFF.services.QualitativeService;
import com.ashlieernst.scoreCardsFF.services.ScoreCardService;
import com.ashlieernst.scoreCardsFF.services.UserService;


import jakarta.servlet.http.HttpSession;

import jakarta.validation.Valid;


@Controller

public class HomeController {
	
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
	
	
	@GetMapping("/")
	public String index(
			@ModelAttribute("registerUser")User user,
			@ModelAttribute("UserId") Login login) {
		
		return "userLogin";
	}
	
	@PostMapping("/register")
	public String register(
			@Valid@ModelAttribute("registerUser") User user,
			BindingResult result,
			Model model, HttpSession session
			) {
		 User thisUser = userService.register(user, result);
		
		if(result.hasErrors()) {
			model.addAttribute("UserId", new Login());
			return "redirect:/";
		}
			System.out.println("----------- ");
			System.out.println(thisUser.getId());
			
			session.setAttribute("UserId", thisUser.getId());
			return "redirect:/home";
	}
	
	@PostMapping("/login")
	public String loginUser(
			@Valid@ModelAttribute("UserId") Login login,
			BindingResult result,
			Model model, HttpSession session
			) {
		
			User thisUser = userService.login(login, result);
		
		if(result.hasErrors()) {
			model.addAttribute("registerUser", new User());
			return "index.jsp";
		}
			session.setAttribute("UserId", thisUser.getId());
			return "redirect:/home";
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		
		session.invalidate();
		return "redirect:/";
	}
	
	
	@GetMapping("/register")
	public String newRegister(@ModelAttribute("registerUser")User user) {
		return "newRegister";
	}
	
	@GetMapping("/home")
	public String index(Model model, HttpSession session
			){
		Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }
		
		
		List<Employee>allEmployees = employeeService.getAllEmployees();
		allEmployees.sort(Comparator.comparing(Employee::getLastName));
		
		List<Employee> westLoop = allEmployees.stream()
		        .filter(e -> "West Loop".equalsIgnoreCase(e.getLocation()))
		        .toList();

		    List<Employee> buckTown = allEmployees.stream()
		        .filter(e -> "Buck Town".equalsIgnoreCase(e.getLocation()))
		        .toList();
		    
		    List<Employee> lincolnPark = allEmployees.stream()
			        .filter(e -> "Lincoln Park".equalsIgnoreCase(e.getLocation()))
			        .toList();
		    
		    List<Employee> naperville = allEmployees.stream()
			        .filter(e -> "Naperville".equalsIgnoreCase(e.getLocation()))
			        .toList();
		    
		    List<Employee> highlandPark = allEmployees.stream()
			        .filter(e -> "Highland Park".equalsIgnoreCase(e.getLocation()))
			        .toList();

		    List<Employee> stPaul = allEmployees.stream()
			        .filter(e -> "St. Paul".equalsIgnoreCase(e.getLocation()))
			        .toList();

		    model.addAttribute("westLoopEmployees", westLoop);
		    model.addAttribute("buckTownEmployees", buckTown);
		    model.addAttribute("lincolnParkEmployees", lincolnPark);
		    model.addAttribute("napervilleEmployees", naperville);
		    model.addAttribute("highlandParkEmployees", highlandPark);
		    model.addAttribute("stPaulEmployees", stPaul);
		    model.addAttribute("employee", new Employee());
		    model.addAttribute("allEmployeesFromController", employeeService.findByTerminatedFalse());
		return "employeeHome";
	}

	@PostMapping("/addEmployee")
	public String addEmployee (
	    @Valid @ModelAttribute("employee") Employee employee,
	    BindingResult result,
	    HttpSession session) {
	    
	    Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }
	    
	    if (result.hasErrors()) {
	        return "employeeHome"; 
	    }

	    employeeService.saveEmployee(employee);
	    
	    return "redirect:/home"; 
	}

	@GetMapping("/terminated")
	public String terminatedEmployees(Model model, HttpSession session) {
		
	    Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }
		model.addAttribute("employees", employeeService.getTerminatedEmployees());
		
		return "terminatedEmployees";
		
	}
	
	@GetMapping("/employee/scorecard/{id}")
	public String viewEmployeeScorecards(
	    Model model,
	    @PathVariable("id") Long id,
	    HttpSession session) {

	    Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }

	    Employee employee = employeeService.findByIdWithScorecards(id);

	    List<ScoreCard> submittedScorecards = scorecardRepository
	        .findByEmployeeIdAndSubmittedTrueOrderByCreatedAtDesc(id);

	    List<ScoreCard> allScorecards = scorecardService.findByEmployeeId(id);
	    List<Qualitative> qualitative = qualRepository.findByEmployeeIdOrderByCreatedAtDesc(id);


	    Map<String, Qualitative> qualitativeByQuarter = new HashMap<>();
	    for (Qualitative q : qualitative) {
	        qualitativeByQuarter.put(q.getQuarter(), q);
	    }

	    Map<String, String> qualitativeLabels = new HashMap<>();
	    qualitativeLabels.put("areaOfConcern", "Area of Concern");
	    qualitativeLabels.put("developmentArea", "Development Area");
	    qualitativeLabels.put("meets", "Meets");
	    qualitativeLabels.put("Exceeds", "Exceeds");
	    qualitativeLabels.put("roleModel", "Role Model");

	    Map<String, Double> averages = scorecardService.calculateAverages(id, 4);

	    model.addAttribute("employee", employee);
	    model.addAttribute("submittedScorecards", submittedScorecards); 
	    model.addAttribute("allScorecards", allScorecards);   
	    model.addAttribute("qualitative", qualitative);
	    model.addAttribute("qualitativeByQuarter", qualitativeByQuarter);
	    model.addAttribute("qualitativeLabels", qualitativeLabels);
	    model.addAllAttributes(averages);

	    return "employeeScoreCard";
	}
	
	@GetMapping("/employee/terminate/{id}")
	public String terminateEmployee(@PathVariable("id")Long id, HttpSession session) {
	    Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }
		
		Employee employee = employeeService.getOneEmployee(id);
		employee.setTerminated(true);
		employeeService.saveEmployee(employee);
			 
		return "redirect:/terminated";
	}
	
	@GetMapping("/employee/delete/{id}")
	public String permanentlyDeleteEmployee(@PathVariable("id") Long id, HttpSession session) {
	    Long userId = (Long) session.getAttribute("UserId");
	    if (userId == null) {
	        return "redirect:/";
	    }

	    Employee employee = employeeRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Employee not found"));

	    employeeRepository.delete(employee); 
	    return "redirect:/terminated";
	}
}
