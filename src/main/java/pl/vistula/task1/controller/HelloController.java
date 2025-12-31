package pl.vistula.task1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    @GetMapping("/")
    @ResponseBody
    public String hello() {
        return "Hello World from Spring Boot!";
    }

    @GetMapping("/greeting")
    public String greeting(
            @RequestParam(name = "name", required = false, defaultValue = "Student") String name,
            Model model) {
        
        model.addAttribute("name", name);
        return "greeting";
    }

    @GetMapping("/info")
    @ResponseBody
    public String info() {
        return "Task 1 - Spring MVC Application\n" +
               "Version: 1.0.0\n" +
               "Author: Vistula Student\n" +
               "Framework: Spring Boot 3.2.1";
    }
}
