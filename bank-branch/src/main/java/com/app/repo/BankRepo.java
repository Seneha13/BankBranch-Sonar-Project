package com.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.entity.Bank;

@Repository
public interface BankRepo extends JpaRepository<Bank,Integer> {

}
