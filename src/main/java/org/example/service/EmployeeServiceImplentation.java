package org.example.service;

import org.example.dao.EmployeeDaoImplementation;

import java.sql.SQLException;
import java.sql.Date;

public class EmployeeServiceImplentation implements IEmployeeService{

    public EmployeeServiceImplentation(EmployeeDaoImplementation employeeDao) {

    }

    @Override
    public String InsertEmployee(int id, String name, String email, String gender, Date dob, int salary,int marks) throws SQLException {

        EmployeeDaoImplementation daoImplementation = new EmployeeDaoImplementation();

        return daoImplementation.createEmployee(id, name, email, gender, dob, salary,marks);
    }
}

