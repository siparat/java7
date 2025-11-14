package springboot.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@org.springframework.stereotype.Controller
public class Controller {
    @GetMapping("/")
    public String showForm() {
        return "form";
    }

    @PostMapping("/square")
    public String calculateSquare(@RequestParam("number") double number, Model model) {
        double result = number * number;
        model.addAttribute("number", number);
        model.addAttribute("result", result);
        return "result";
    }
}