
package klu.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.model.Recharge;
import klu.repository.RechargeRepository;

@Service
public class RechargeManager {
	@Autowired
	RechargeRepository rr;
	public String addrecharge(Recharge r) {
		 r.setDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
		rr.save(r);
		return "200::Recharged successfully";
	}
	public List<Recharge> getAllRecharges(Recharge r){
		return rr.findAll();
	}

}
