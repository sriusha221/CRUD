package com.tnsif.Crudkprit.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.Crudkprit.Entity.Employe;
import com.tnsif.Crudkprit.repository.EmployeRepo;


//import com.example.kpritcurd.entity.Employee;
//import com.example.kpritcurd.repository.EmployeeRepo;

@Service
public class EmpService {

	//insert,delete,retrieve,update
	@Autowired
	public EmployeRepo erepo;
	
	//inserting data
	public Employe addEmployee(Employe emp) {
		return erepo.save(emp);
		
	}
	
	//getting the data from database
	public List<Employe> getEmploye() {
		return erepo.findAll();
	}
	
	//delete the data from database
	public void deleteEmp(int eid) {
		erepo.deleteById(eid);
	}
	
	//update data
		//update Employee set edept="HR" where eid=101;
		public Employe updateEmp(Employe emp) {
			
			Integer eid=emp.getEid();
			//getEid-->userinput
			//findbyid-->db input
			Employe emp1=erepo.findById(eid).get();
			emp1.setEname(emp.getEname());
			emp1.setSal(emp.getSal());
			return erepo.save(emp1);
	
}
}