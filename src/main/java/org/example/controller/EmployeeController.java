package org.example.controller;

import org.example.dao.EmployeeDaoImplementation;
import org.example.service.EmployeeServiceImplentation;
import org.example.service.IEmployeeService;

import java.sql.Date;
import java.sql.SQLException;

public class EmployeeController {


   private IEmployeeService iEmployeeService;

    public EmployeeController(IEmployeeService iEmployeeService) {
        this.iEmployeeService = iEmployeeService;
    }

    public static void main(String[] args) throws SQLException {
        EmployeeDaoImplementation employeeDao = new EmployeeDaoImplementation();

        IEmployeeService service = new EmployeeServiceImplentation(employeeDao);

        String rowInserted = service.InsertEmployee(101, "Lalit",
                "L@gmail.com", "male", Date.valueOf("2012-05-01"), 1200,76);

        System.out.println(rowInserted);
    }
}



