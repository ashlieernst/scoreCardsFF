package com.ashlieernst.scoreCardsFF.controllers;

import com.ashlieernst.scoreCardsFF.models.Employee;
import com.ashlieernst.scoreCardsFF.models.ScoreCard;
import com.ashlieernst.scoreCardsFF.services.EmployeeService;
import com.ashlieernst.scoreCardsFF.services.FileUploadService;
import com.ashlieernst.scoreCardsFF.repositories.EmployeeRepository;
import com.ashlieernst.scoreCardsFF.repositories.ScoreCardRepository;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Controller
public class FileUploadController {

    @Autowired
    private FileUploadService fileUploadService;

    @Autowired
    private ScoreCardRepository scoreCardRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/upload")
    public String showUploadForm(Model model) {
        List<ScoreCard> unsubmitted = scoreCardRepository.findBySubmittedFalseWithEmployee();
        unsubmitted.sort(Comparator.comparing((ScoreCard s) -> s.getEmployee().getLocation().toLowerCase())
                .thenComparing(ScoreCard::getCreatedAt));


        model.addAttribute("unsubmittedScorecards", unsubmitted);
        return "uploadFile"; 
    }

    @PostMapping("/uploadMultipleExcel")
    public String uploadMultiple(
        @RequestParam("excelFile") MultipartFile file,
        Model model, HttpSession session, RedirectAttributes redirectAttrs
    ) throws IOException {
    	
    	List<ScoreCard> uploadedScorecards = new ArrayList<>();

        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            if (rows.hasNext()) rows.next(); // Skip header

            while (rows.hasNext()) {
                Row row = rows.next();
                
                Cell dateCell = row.getCell(0);
                String quarter = "";
                if (DateUtil.isCellDateFormatted(dateCell)) {
                    Date date = dateCell.getDateCellValue();
                    SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
                    quarter = sdf.format(date); 
                }

                String location = getCellString(row.getCell(1))
                        .replaceAll("\\.", "")     
                        .replaceAll("\\s+", " ")    
                        .trim()
                        .toLowerCase();         

                String firstName = getCellString(row.getCell(2)).trim();
                String lastName  = getCellString(row.getCell(3)).trim();

                Optional<Employee> empOpt = employeeRepository.findByFirstNameIgnoreCaseAndLastNameIgnoreCaseAndLocationIgnoreCase(firstName, lastName, location);
                if (empOpt.isEmpty()) continue;
                
                Employee employee = empOpt.get();

                ScoreCard scoreCard = new ScoreCard();
                scoreCard.setEmployee(employee);
                scoreCard.setQuarter(quarter);

                double utilization = parsePercentageOrNumber(row.getCell(4));
                scoreCard.setUtilization(utilization);
                scoreCard.setUtilPoints(getUtilPoints(utilization));

                double specificRequests = parsePercentageOrNumber(row.getCell(5));
                scoreCard.setSpecificRequests(specificRequests);
                scoreCard.setRequestPoints(getRequestPoints(specificRequests));

                double productRetail = parsePercentageOrNumber(row.getCell(6));
                scoreCard.setProductRetail(productRetail);
                scoreCard.setProductPoints(getProductPoints(productRetail));

                double averageTicket = parseDollarOrNumber(row.getCell(7));
                scoreCard.setAverageTicket(averageTicket);
                scoreCard.setAvgTicketPoints(getAvgTicketPoints(averageTicket));

                Double members = getCellValueAsDouble(row.getCell(8));
                scoreCard.setTotalMembers(members != null ? members.intValue() : 0);
                
                scoreCard.setQualPoints(0);
                scoreCard.setTotalPoints(0);
                scoreCard.setCommCalc(0);
                
                scoreCard.setSubmitted(false);
                scoreCardRepository.save(scoreCard);
            }
           model.addAttribute("uploadedScorecards", uploadedScorecards);
        return "redirect:/upload";
        }
    }

    @PostMapping("/saveScorecards")
    public String saveScorecards(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        List<ScoreCard> scorecards = (List<ScoreCard>) session.getAttribute("scorecardsToSave");

        if (scorecards != null && !scorecards.isEmpty()) {
            scoreCardRepository.saveAll(scorecards);
            session.removeAttribute("scorecardsToSave");
            model.addAttribute("message", "Saved " + scorecards.size() + " scorecards successfully.");
        } else {
            model.addAttribute("message", "No scorecards to save.");
        }

        return "uploadFile";
    }
    private String getCellString(Cell cell) {
        if (cell == null) return "";
        return cell.getCellType() == CellType.STRING
            ? cell.getStringCellValue()
            : String.valueOf(cell.getNumericCellValue());
    }
    
    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        if (cell.getCellType() == CellType.STRING) return cell.getStringCellValue();
        if (cell.getCellType() == CellType.NUMERIC) return String.valueOf((int) cell.getNumericCellValue());
        if (cell.getCellType() == CellType.BOOLEAN) return String.valueOf(cell.getBooleanCellValue());
        return "";
    }

    private Double getCellValueAsDouble(Cell cell) {
        if (cell == null) return null;
        if (cell.getCellType() == CellType.NUMERIC) return cell.getNumericCellValue();
        if (cell.getCellType() == CellType.STRING) {
            try {
                return Double.parseDouble(cell.getStringCellValue());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    private int parseIntSafe(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String cleanPercent(String value) {
        return value.replace("%", "").trim();
    }
    
    private double parsePercentageOrNumber(Cell cell) {
        if (cell == null) return 0.0;

        try {
            if (cell.getCellType() == CellType.NUMERIC) {
                double raw = cell.getNumericCellValue();
                return Math.round(raw * 100.0);  // 0.88 → 88.0
            } else {
                String raw = cell.toString().replace("%", "").trim();  // "88%"
                double val = Double.parseDouble(raw);
                return Math.round(val);  // "88" → 88.0
            }
        } catch (Exception e) {
            return 0.0;
        }
    }
    
    private double parseDollarOrNumber(Cell cell) {
        if (cell == null) return 0.0;
        try {
            if (cell.getCellType() == CellType.NUMERIC) {
                return cell.getNumericCellValue();
            } else {
                String raw = cell.toString().replace("$", "").trim();
                return Double.parseDouble(raw);
            }
        } catch (Exception e) {
            return 0.0;
        }
    }
    private int getUtilPoints(double val) {
        if (val >= 80) return 5;
        if (val >= 75) return 4;
        if (val >= 70) return 3;
        if (val >= 65) return 2;
        return 1;
    }

    private int getRequestPoints(double val) {
        if (val >= 40) return 5;
        if (val >= 30) return 3;
        if (val >= 20) return 2;
        return 1;
    }

    private int getProductPoints(double val) {
        if (val >= 15) return 5;
        if (val >= 12) return 4;
        if (val >= 9) return 3;
        if (val >= 6) return 2;
        return 1;
    }

    private int getAvgTicketPoints(double val) {
        if (val >= 130) return 5;
        if (val >= 120) return 4;
        if (val >= 110) return 3;
        if (val >= 100) return 2;
        return 1;
    }
}

