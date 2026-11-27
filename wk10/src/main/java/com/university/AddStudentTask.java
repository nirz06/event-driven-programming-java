package com.university;

import javafx.concurrent.Task;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddStudentTask extends Task<Void> {
    private final String registrationNumber;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final int programId;

    public AddStudentTask(String registrationNumber, String firstName, String lastName,
                          String email, int programId) {
        this.registrationNumber = registrationNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.programId = programId;
    }

    @Override
    protected Void call() throws Exception {
        String sql = "INSERT INTO students "
                   + "(registration_number, first_name, last_name, email, program_id) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, registrationNumber);
            statement.setString(2, firstName);
            statement.setString(3, lastName);
            statement.setString(4, email);
            statement.setInt(5, programId);
            statement.executeUpdate();
        }
        return null;
    }
}
