package murach.business;

import java.io.Serializable;

public class User implements Serializable {
    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String wantUpdates;

    public User() {
        firstName = "";
        lastName = "";
        email = "";
        address = "";
        wantUpdates = "Yes";
    }

    public User(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.address = "";
        this.wantUpdates = "Yes";
    }

    public User(String firstName, String lastName, String email,
                String address, String wantUpdates) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.address = address != null ? address : "";
        this.wantUpdates = wantUpdates != null ? wantUpdates : "No";
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getWantUpdates() {
        return wantUpdates;
    }

    public void setWantUpdates(String wantUpdates) {
        this.wantUpdates = wantUpdates;
    }
}
