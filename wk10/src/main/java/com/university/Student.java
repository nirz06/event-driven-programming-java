package com.university;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Student {
    private final IntegerProperty studentId = new SimpleIntegerProperty();
    private final StringProperty registrationNumber = new SimpleStringProperty();
    private final StringProperty firstName = new SimpleStringProperty();
    private final StringProperty lastName = new SimpleStringProperty();
    private final StringProperty email = new SimpleStringProperty();
    private final IntegerProperty programId = new SimpleIntegerProperty();

    public Student(int studentId, String registrationNumber, String firstName,
                   String lastName, String email, int programId) {
        setStudentId(studentId);
        setRegistrationNumber(registrationNumber);
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
        setProgramId(programId);
    }

    public int getStudentId() { return studentId.get(); }
    public void setStudentId(int value) { studentId.set(value); }
    public IntegerProperty studentIdProperty() { return studentId; }

    public String getRegistrationNumber() { return registrationNumber.get(); }
    public void setRegistrationNumber(String value) { registrationNumber.set(value); }
    public StringProperty registrationNumberProperty() { return registrationNumber; }

    public String getFirstName() { return firstName.get(); }
    public void setFirstName(String value) { firstName.set(value); }
    public StringProperty firstNameProperty() { return firstName; }

    public String getLastName() { return lastName.get(); }
    public void setLastName(String value) { lastName.set(value); }
    public StringProperty lastNameProperty() { return lastName; }

    public String getEmail() { return email.get(); }
    public void setEmail(String value) { email.set(value); }
    public StringProperty emailProperty() { return email; }

    public int getProgramId() { return programId.get(); }
    public void setProgramId(int value) { programId.set(value); }
    public IntegerProperty programIdProperty() { return programId; }
}
