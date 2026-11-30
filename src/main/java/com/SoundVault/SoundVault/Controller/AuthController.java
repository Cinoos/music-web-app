package com.SoundVault.SoundVault.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.SoundVault.SoundVault.model.User;
import com.SoundVault.SoundVault.service.UserService;

@Controller 
public class AuthController {
    
    @Autowired 
    private UserService userService;

    @GetMapping ("/register")
    public String showRegistrationForm(Model model) {

    model.addAttribute("user", new User());

    return "register";
    }

    @PostMapping  ("/register")
    public String registerUser( @ModelAttribute User user, @RequestParam("confirmPassword") String confirmPassword, Model model) {

    // check if passwords match
    if (!user.getPassword().equals(confirmPassword)) {
        model.addAttribute("error", "Passwords do not match.");
        return "register";
    }

        userService.registerUser(user);
        return "redirect:/userlogin";
    }
}