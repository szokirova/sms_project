package entity;

import enums.Status;
import enums.UserRole;

import java.io.Serializable;

public class User implements Serializable {
    private  String id;

    private String fullname;

    private String email;
    private String password;

    private Status status;

    private UserRole role;

    public User(String id, String fullname, String email, String password, Status status, UserRole role) {
        this.id = id;
        this.fullname = fullname;
        this.email = email;
        this.password = password;
        this.status = status;
        this.role = role;
    }

    public String getId() {
        return id;
    }


    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }


    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public UserRole getRole() {
        return role;
    }


    @Override
    public String toString() {
        return "User{" +
                "fullname='" + fullname + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
