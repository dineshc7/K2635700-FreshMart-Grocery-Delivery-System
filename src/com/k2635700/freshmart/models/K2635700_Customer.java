package com.k2635700.freshmart.models;

public class K2635700_Customer {

    private String nic;
    private String fullName;
    private String contactNumber;
    private String address;
    private String email;

    public K2635700_Customer(
            String nic,
            String fullName,
            String contactNumber,
            String address,
            String email) {

        this.nic = nic;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.address = address;
        this.email = email;
    }

    public String getNic() {
        return nic;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {

        return String.format(
            "%s (%s)",
            fullName,
            nic
        );
    }
}