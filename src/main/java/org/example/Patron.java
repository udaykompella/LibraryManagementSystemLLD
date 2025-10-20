package org.example;

public class Patron {

    String patronName;
    String patronId;

    public Patron(String patronName, String patronId) {
        this.patronName = patronName;
        this.patronId = patronId;
    }

    public String getPatronName() {
        return patronName;
    }

    public void setPatronName(String patronName) {
        this.patronName = patronName;
    }

    public String getPatronId() {
        return patronId;
    }

    public void setPatronId(String patronId) {
        this.patronId = patronId;
    }
}
