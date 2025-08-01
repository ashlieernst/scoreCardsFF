package com.ashlieernst.scoreCardsFF.services;

import com.ashlieernst.scoreCardsFF.models.Employee;
import com.ashlieernst.scoreCardsFF.models.ScoreCard;
import com.ashlieernst.scoreCardsFF.repositories.EmployeeRepository;
import com.ashlieernst.scoreCardsFF.repositories.ScoreCardRepository;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.*;

@Service
public class FileUploadService {

    private final EmployeeRepository employeeRepository;
    private final ScoreCardRepository scoreCardRepository;

    public FileUploadService(EmployeeRepository employeeRepository, ScoreCardRepository scoreCardRepository) {
        this.employeeRepository = employeeRepository;
        this.scoreCardRepository = scoreCardRepository;
    }

    //don't save yet
    public List<ScoreCard> parseExcel(MultipartFile file) throws Exception {
        List<ScoreCard> scoreCards = new ArrayList<>();

        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            boolean firstRow = true;

            for (Row row : sheet) {
                if (firstRow) {
                    firstRow = false;
                    continue;
                }
                
                Cell quarterCell = row.getCell(0); 
                String quarter = quarterCell.getStringCellValue().trim(); 

                
                String employeeName = getCellString(row.getCell(2));
                String[] parts = employeeName.trim().split("\\s+", 2);
                String firstName = parts[0];
                String lastName = (parts.length > 1) ? parts[1] : "";

                Optional<Employee> employeeOpt = employeeRepository.findByFirstNameAndLastName(firstName, lastName);
                if (employeeOpt.isEmpty()) continue;

                Employee employee = employeeOpt.get();

                ScoreCard scoreCard = new ScoreCard();
                scoreCard.setEmployee(employee);
                scoreCard.setQuarter(quarter);
                scoreCard.setUtilization((Double)getCellDouble(row.getCell(1)));
                scoreCard.setSpecificRequests((Double)getCellDouble(row.getCell(2)));
                scoreCard.setProductRetail((Double)getCellDouble(row.getCell(3)));
                scoreCard.setAverageTicket((Double)getCellDouble(row.getCell(4)));
                scoreCard.setTotalMembers((int) getCellDouble(row.getCell(5)));

                scoreCards.add(scoreCard);
            }
        }

        return scoreCards;
    }

    //  Save scorecards later (after user clicks "Save")
    public List<ScoreCard> saveScorecards(List<ScoreCard> scoreCards) {
    	Iterable<ScoreCard> saved = scoreCardRepository.saveAll(scoreCards);
    	List<ScoreCard> savedList = new ArrayList<>();
    	saved.forEach(savedList::add);
    	return savedList;
    }
    
    private String getCellString(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf(cell.getNumericCellValue());
            default -> "";
        };
    }

    private double getCellDouble(Cell cell) {
        if (cell == null) return 0;
        return switch (cell.getCellType()) {
            case NUMERIC -> cell.getNumericCellValue();
            case STRING -> {
                try {
                    yield Double.parseDouble(cell.getStringCellValue().trim());
                } catch (NumberFormatException e) {
                    yield 0;
                }
            }
            default -> 0;
        };
    }
}

