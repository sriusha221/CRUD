package com.tnsif.Curdkprit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tnsif.Crudkprit.Entity.Employee;


@Repository
public interface EmpRepo extends JpaRepository<Employee,Integer> {
	    // Example of custom query method
	    // List<Emo> findByName(String name);
		

	}
