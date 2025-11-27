package klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.model.Balance;
import klu.repository.BalanceRepository;

@Service
public class BalanceManager {
	@Autowired
	BalanceRepository br;
	public String checkBalance(Balance b) {
		br.save(b);
		return "200::Balance updated";
	}
	public List<Balance> getAllBalances(Balance b) {
		return br.findAll();
	}

}
