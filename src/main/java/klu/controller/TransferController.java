package klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.model.Transfer;
import klu.service.TransferManager;

@RestController
@RequestMapping("/transfer")
@CrossOrigin("*")
public class TransferController {
	@Autowired
	TransferManager tm;
	@PostMapping("/tarnsferMoney")
	public String transferMoney(@RequestBody Transfer t) {
		return tm.transferMoney(t);
	}
	@GetMapping("/getTransfers")
	public List<Transfer> getAllTransfers(Transfer t){
		return tm.getAllTransactions(t);
	}

}
