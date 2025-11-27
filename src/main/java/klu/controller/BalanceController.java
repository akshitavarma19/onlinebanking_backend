package klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.model.Balance;
import klu.service.BalanceManager;

@RestController
@RequestMapping("/balance")
@CrossOrigin("*")
public class BalanceController {
	@Autowired
	BalanceManager bm;
	@PostMapping("/check")
	public String checkBalance(Balance b) {
		return bm.checkBalance(b);
	}
	@GetMapping("/list")
    public List<Balance> getAllBalances(Balance b) {
        return bm.getAllBalances(b);
    }
	
}
