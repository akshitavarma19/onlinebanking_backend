package klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.model.Recharge;
import klu.service.RechargeManager;

@RestController
@RequestMapping("/recharge")
@CrossOrigin("*")
public class RechargeController {
	@Autowired
	RechargeManager rm;
	@PostMapping("/addrecharge")
	public String addRecharge(@RequestBody Recharge r) {
		return rm.addrecharge(r);
	
	}
	@GetMapping("/getRecharges")
	public List<Recharge> getAllRecharges(Recharge r){
		return rm.getAllRecharges(r);
	}

}
