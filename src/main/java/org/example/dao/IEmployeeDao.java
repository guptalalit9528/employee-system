package org.example.dao;

import java.sql.SQLException;
import java.sql.Date;

public interface IEmployeeDao {

    public String createEmployee (int id,
                                    String name,
                                    String email,
                                    String gender,
                                    Date dob,
                                    int salary,
                                    int marks
    ) throws SQLException;
}
