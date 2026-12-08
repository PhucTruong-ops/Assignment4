
package com.example.gradesubmission;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GradeController {

    List<Grade> studentGrades = Arrays.asList(
        new Grade("Harry", "Potter", "Software Engineering", "95", "A"),
        new Grade("Hermione", "Granger", "Mathematics", "98", "A+"),
        new Grade("Ron", "Weasley", "Computer Science", "85", "B"),
        new Grade("Neville", "Longbottom", "Database Systems", "90", "A-"),
        new Grade("Luna", "Lovegood", "Data Analytics", "88", "B+")
    );

    @GetMapping("/grades")
    public String getGrades(Model model) {
        model.addAttribute("grades", studentGrades);
        return "grades";
    }
}
