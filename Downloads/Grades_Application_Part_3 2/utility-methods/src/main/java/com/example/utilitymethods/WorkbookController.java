
package com.example.utilitymethods;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WorkbookController {

    @GetMapping(value="/")
    public String getMethodName(Model model) {

        String message = "I am studying Spring Boot";

        boolean result = message.contains("Spring");

        model.addAttribute("menu", message);
        model.addAttribute("result", result);

        return "view";
    }
}
