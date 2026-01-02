package com.university.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.university.model.University;
import com.university.service.UniversityService;

@Controller
public class UniversityController {
	@Autowired
	private UniversityService universityService;

	@GetMapping("/homePage")
	public String home() {
		return "home";
	}

	@GetMapping("/registerPage")
	public String showRegisterForm(Model model) {
		model.addAttribute("university", new University());
		return "register";
	}

	@PostMapping("/saveData")
	public String saveData(@ModelAttribute("university") University university, Model model) {

		try {
			University dbuniversity = universityService.save(university);
			model.addAttribute("sucess", "user register successfully");
		} catch (Exception e) {
			String errorMessage = e.getMessage();
			if (errorMessage.contains("Duplicate")) {
				model.addAttribute("failed", "user register not successfully. Due to email id already exist");
			}
			return "error";
		}
		return "successRegister";
	}

	@GetMapping("/showData")
	public String showUniversity(Model model) {
		List<University> listUniversity = universityService.showuniversityDatials();
		model.addAttribute("lUniversity", listUniversity);
		return "viewUniversity";
	}

	@GetMapping("/updateData")
	public String updateName(Model model) {
		model.addAttribute("university", new University());
		return "update";
	}

	@GetMapping("/university/edit/{id}")
	public String editUniversity(@PathVariable Long id, Model model) {

		University university = universityService.getUniversityById(id);
		model.addAttribute("university", university);

		return "editPage";
	}

	@GetMapping("/university/delete/{id}")
	public String deleteUniversity(@PathVariable Long id, Model model) {
		universityService.deleteUniversity(id);
		return "home";
	}

	@PutMapping("/update/name")
	public String updateName(@ModelAttribute("university") University university) {
		universityService.updateUniversity(university);
		return "home";
	}

	@PutMapping("/updateuniversity")
	public String updateUniversity(@ModelAttribute("university") University university) {
		universityService.updateUniversity(university);
		System.out.println("===========university============");
		return "home";
	}

	@GetMapping("/deletePage")
	public String deletePage(Model model) {
		model.addAttribute("university", new University());
		return "delete";
	}

	@DeleteMapping("/deleteData")
	public String deleteuniversity(@RequestParam Long id) {
		universityService.deleteUniversity(id);
		return "home";
	}

	 @GetMapping("/loginPage")
	    public String showLogin() {
	        return "login";
	    }
	 @GetMapping("/register")
	    public String showRegisterPage(Model model) {
	        model.addAttribute("university", new University());
	        return "register";        
	 }
	 @GetMapping("/forgot-password")
	    public String showForgotPage() {
	        return "forgot-password";
	    }
	 @PostMapping("/login")
   public String doLogin(@RequestParam String username,
                         @RequestParam String password,
                         Model model) {

       University dbsavedUniversity = universityService.getUniversityByEmailAndPass(username,password);

       if (dbsavedUniversity != null &&
               username.equals(dbsavedUniversity.getEmail()) &&
               password.equals(dbsavedUniversity.getPassword())) {

           model.addAttribute("university", dbsavedUniversity.getName());
           return "home";
       }

       model.addAttribute("error", "Invalid username or password");
       return "login";
   }
	 @PostMapping("/register")
	    public String createAccount(@ModelAttribute University university, Model model) {

	        // save user
	        universityService.saveUniversity(university);

	        // send data to success page
	        model.addAttribute("createdUser", university);
	        return "accountSuccess";
	    }
	 @PostMapping("/reset-password")
	    public String resetPassword(@RequestParam String email,
	                                @RequestParam String password,
	                                Model model) {

	        University university = universityService.findByEmail(email);

	        if (university != null) {
	        	university.setPassword(password);
	            universityService.updatePassword(university);
	        }

	        model.addAttribute("success", "Password updated successfully");
	        return "login";
	    }

	    
}
