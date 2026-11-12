package ca.sheridancollege.smelaj.controllers;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.smelaj.beans.Review;
import ca.sheridancollege.smelaj.database.DatabaseAccess;

@Controller
public class ReviewController {
	
	@Autowired
	private DatabaseAccess da;
	
	
	@GetMapping("/")
	public String index(Model model) {
		
		model.addAttribute("review", new Review());
		model.addAttribute("reviewList", da.getAllReviews());
		
		return "index";
		
	}
	
	@PostMapping("/insertReview")
	public String insertReview(@ModelAttribute Review review, Model model) {
		
		review.setReviewDate(LocalDate.now());
		review.setReviewTime(LocalTime.now());
		
		da.insertReview(review);
		model.addAttribute("review", new Review());
		
		return "redirect:/";
		
	}

	@GetMapping("/deleteReviewById/{id}")
	public String deleteReviewById(Model model, @PathVariable("id") Long id) {
		da.deleteReviewById(id);
		return "redirect:/";
		
	}
	
	@GetMapping("/editReviewById/{id}")
	public String editReviewById(Model model, @PathVariable("id") Long id) {
		
		Review review = da.getReviewById(id).get(0);
		model.addAttribute("review", review);
		da.deleteReviewById(id);
		model.addAttribute("reviewList", da.getAllReviews());
		return "index";
		
	}
}
