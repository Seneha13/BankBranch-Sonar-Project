package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.Bank;
import com.app.repo.BankRepo;

@RestController
@RequestMapping("/api/bank")
@CrossOrigin(origins="http://localhost:5173/")
public class BankController {
	
	@Autowired
	private BankRepo bankrepo;
	
	@PostMapping
	public Bank create(@RequestBody Bank bank) {
		return bankrepo.save(bank);
	}

	
	@GetMapping
	public List<Bank> getAll(){
		return bankrepo.findAll();
	}
	
	@PutMapping
	public Bank update(@RequestParam Integer id,@RequestBody Bank bank) {
		Bank existing =bankrepo.findById(id).orElseThrow();
		existing.setBankName(bank.getBankName());
		return bankrepo.save(existing);
	}
	
	@DeleteMapping
	public String delete(@RequestParam Integer id) {
		bankrepo.deleteById(id);
		return "Deleted successfully";
	}
}
