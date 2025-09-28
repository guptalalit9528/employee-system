package org.example.dao;

import org.example.entity.Employee;
import org.example.util.DBConnectionUtil;
import org.example.util.DBQuery;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

public class EmployeeDaoImplementation implements IEmployeeDao{

    @Override
    public String createEmployee(int id, String name, String email, String gender, Date dob, int salary,int marks) throws SQLException {

        PreparedStatement preparedStatement =
                DBConnectionUtil.getPreparedStatement(DBQuery.INSERT_EMPLOYEE_QUERY);

        String rowInsert = "";
        preparedStatement.setInt(1, id);
        preparedStatement.setString(2, name);
        preparedStatement.setString(3, email);
        preparedStatement.setString(4, gender);
        preparedStatement.setDate(5, dob);
        preparedStatement.setInt(6, salary);
        preparedStatement.setInt(7,marks);
        int rowsInserted = preparedStatement.executeUpdate();

        if (rowsInserted > 0) {
           // employee = enrichEmployee(id, name, email, gender, dob, salary);
            rowInsert = "Data Inserted";
        }

        return rowInsert;
    }


    private Employee enrichEmployee(int id, String name, String email, String gender, Date dob, int salary, int marks) {

        return null;
    }
}
