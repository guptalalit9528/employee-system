package org.example.service;

import java.sql.SQLException;
import java.sql.Date;

public interface IEmployeeService {

    public String InsertEmployee(int id,
                                   String name,
                                   String email,
                                   String gender,
                                   Date dob,
                                   int salary,
                                   int marks)
            throws SQLException;
}
