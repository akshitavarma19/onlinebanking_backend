package klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import klu.model.Loans;

@Repository
public interface LoansRepository extends JpaRepository<Loans, Long>{

}
