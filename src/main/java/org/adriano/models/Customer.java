package org.adriano.models;

public class Customer extends Person {
    private String address;

    public Customer() {
        super();
    }

    public Customer(int id, String name, String surname, String gender, String email, String phone, String address) {
        super(id, name, surname, gender, email, phone);
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getRole() {
        return "CUSTOMER";
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", surname='" + getSurname() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", phone='" + getPhone() + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
