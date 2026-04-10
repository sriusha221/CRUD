package com.tnsif.Crudkprit.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tnsif.Crudkprit.Entity.Employe;
import com.tnsif.Crudkprit.service.EmpService;


//controller class communicates with postman
//execution flow
//postman->controller->service->repository->database
@RestController
public class Empcontroller {

	@Autowired
	public EmpService es;
	
	//insert
	@PostMapping("/addemp")
	public Employe addEmployee(@RequestBody Employe emp) {
		return es.addEmployee(emp);
	}
	
	
	//Get
	@GetMapping("/getemp")
	public List<Employe> getEmploye() {
			return es.getEmploye();
    }
	
	//delete
	@DeleteMapping("/deleteeid/{eid}")
	public void deleteEmploye(@PathVariable int eid) {
		  es.deleteEmp(eid);
	}
				
	@PutMapping("/updateemp")
    public Employe updateEmployee(@RequestBody Employe emp) {
		   return es.updateEmp(emp);
	
}
				
}

