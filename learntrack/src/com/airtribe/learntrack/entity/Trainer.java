package com.airtribe.learntrack.entity;

public class Trainer extends Person{

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Trainer)";
    }
}
