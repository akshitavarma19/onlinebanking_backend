package klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.model.Loans;
import klu.repository.LoansRepository;

@Service
public class LoansManager {
	@Autowired
	LoansRepository lr;
	public String addLoan(Loans l) {
		lr.save(l);
		return "200::Loan done Successfully";
	}
	public List<Loans> getLoans(Loans l){
		return lr.findAll();
	}
	

}
