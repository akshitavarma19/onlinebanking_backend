package klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.model.Transfer;
import klu.repository.TransferRepository;

@Service
public class TransferManager {
	@Autowired
	TransferRepository tr;
	public String transferMoney(Transfer t) {
		tr.save(t);
		return "200::Money transfered Successfully";
	}
	public List<Transfer> getAllTransactions(Transfer t){
		return tr.findAll();
	}

}
