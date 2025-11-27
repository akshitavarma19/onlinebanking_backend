package klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import klu.model.Balance;

@Repository
public interface BalanceRepository extends JpaRepository<Balance, Long>{

}
