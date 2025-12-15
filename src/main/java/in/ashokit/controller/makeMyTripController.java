package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.request.Passenger;

@Controller
public class makeMyTripController {

	@PostMapping("/book-ticket")
	public String BookTicket(@ModelAttribute("Passenger") Passenger passenger) {
		System.out.println(passenger);
		return "index";
	}

	@GetMapping("/ticket")
	public String loadForm(Model model) {
		model.addAttribute("passenger", new Passenger());

		return "index";
	}
}
