package org.adriano.models;

public class Clerk extends Person {
    private String username;
    private String password;

    public Clerk() {
        super();
    }

    public Clerk(int id, String name, String surname, String gender, String email, String phone, String username, String password) {
        super(id, name, surname, gender, email, phone);
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String getRole() {
        return "CLERK";
    }

    @Override
    public String toString() {
        return "Clerk{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", surname='" + getSurname() + '\'' +
                ", username='" + username + '\'' +
                '}';
    }
}
