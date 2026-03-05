package com.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.entity.Branch;

@Repository
public interface BranchRepo extends JpaRepository<Branch, Integer> {

}
