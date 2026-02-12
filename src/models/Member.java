package models;

import exception.InvalidMemberDataException;
import interfaces.GymOperations;

public abstract class Member implements GymOperations {
    protected int id;
    protected String name;
    protected int age;
    protected double fee;

    public Member(int id, String name, int age, double fee) throws InvalidMemberDataException {
        this.id = id;
        this.name = name;
        if (age < 0) throw new InvalidMemberDataException("Age cannot be negative!");
        this.age = age;
        this.fee = fee;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | Fee: $" + fee ;
    }
}