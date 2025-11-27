package klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.model.Loans;
import klu.service.LoansManager;

@RestController
@RequestMapping("/loans")
@CrossOrigin("*")
public class LoansController {
	@Autowired
	LoansManager lm;
	@PostMapping("/add")
	public String addLoan(@RequestBody Loans l) {
		return lm.addLoan(l);
	}
	@GetMapping("/getLoans")
	public List<Loans> getLoans(Loans l){
		return lm.getLoans(l);
	}

}
