package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {
	 
	@GetMapping("/login")
    public String showLoginPage() {
        return "login"; // login.html
    }
	
	 @GetMapping("/register")
	    public String showRegisterPage() {
	        return "register"; 
	    }
	 
	 @GetMapping("/home")
	    public String showHomePage() {
	        return "home";
	    }
} 
