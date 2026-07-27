package io.hexlet;

public class User {
    private Long id;
    private String name;
    private String phone;

    public User(String username, String phone) {
        this.name = username;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String username) {
        this.name = username;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
