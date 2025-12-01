package com.jwtCrud.jwtCrud.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jwtCrud.jwtCrud.model.Leave;

@Repository
public interface LeaveRepo extends JpaRepository<Leave,Integer> {

}
