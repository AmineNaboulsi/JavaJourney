package org.example.domaine.model;

public class User {
    private String lastname;

    public User(String lastname) {
        this.lastname = lastname;
    }

    public String getLastName() {
        return this.lastname;
    }
    public void setLastName(String lastname) {
        this.lastname = lastname;
    }
    public String toString() {
        return "User{lastname='" + lastname + "'}";
    }
}
