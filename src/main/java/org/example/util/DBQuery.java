package org.example.util;

public interface DBQuery {
    String INSERT_EMPLOYEE_QUERY = "INSERT INTO employee (id, name, email, gender, dob, salary,marks)\n" +
            "VALUES (?, ?, ?, ?, ?, ?,?);";
}
