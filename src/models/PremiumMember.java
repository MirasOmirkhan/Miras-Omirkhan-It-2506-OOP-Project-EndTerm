package models;

import exception.InvalidMemberDataException;

public class PremiumMember extends Member {
    private String trainer;

    public PremiumMember(int id, String name, int age, double fee, String trainer) throws InvalidMemberDataException {
        super(id, name, age, fee);
        this.trainer = trainer;
    }

    @Override
    public void checkIn() {
        System.out.println(" VIP Check-in: " + name + ". Trainer " + trainer + " is notified.");
    }

    @Override
    public String toString() {
        return super.toString() + " | Trainer: " + trainer ;
    }
}