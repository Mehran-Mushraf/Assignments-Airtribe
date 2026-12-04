package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

public class Student extends Person {

    private String batch;

    private boolean active;

    public Student() {
    }

    public Student(String firstName, String lastName, String email, String batch, boolean active) {

        super(IdGenerator.getNextStudentId(), firstName, lastName, email);
        this.batch = batch;
        this.active = active;
    }

    public Student(String firstName, String lastName, String batch, boolean active) {
        this(firstName, lastName, "", batch, active);
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (" + batch + ")";
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }


}
