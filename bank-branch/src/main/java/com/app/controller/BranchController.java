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
import com.app.entity.Branch;
import com.app.repo.BankRepo;
import com.app.repo.BranchRepo;

@RestController
@RequestMapping("/api/branch")
@CrossOrigin(origins="http://localhost:5173/")
public class BranchController {
	
	@Autowired
	private BranchRepo branchrepo;
	
	@Autowired
	private BankRepo bankrepo;
	
	@GetMapping
	public List<Branch>getAll(){
		return branchrepo.findAll();
	}
	
	@PostMapping
	public Branch create(@RequestParam Integer bankId, @RequestBody Branch branch) {
		Bank bank=bankrepo.findById(bankId).orElseThrow();
		branch.setBank(bank);
		return branchrepo.save(branch);
	}
	@PutMapping
	public Branch update(@RequestParam Integer id,@RequestBody Branch branch) {
		Branch existing=branchrepo.findById(id).orElseThrow();
		existing.setBranchName(branch.getBranchName());
		existing.setIfscCode(branch.getIfscCode());
		existing.setServiceOffered(branch.getServiceOffered());
		return branchrepo.save(existing);
	}
	
	@DeleteMapping
	public String delete(@RequestParam Integer id) {
		branchrepo.deleteById(id);
		return "Deleted successfully";
		
	}

}
