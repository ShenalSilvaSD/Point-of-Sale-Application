package com.springbootacademy.pointofsale.entity;



import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Type;

import java.util.ArrayList;

@Entity
@Table(name = "customer")

public class Customer {

    @Id
    @Column(name = "customer_id" , length = 45)
    private int customerId;

    @Column(name = "customer_name"  ,length = 100 , nullable = false)
    private String customerName;


    @Column(name = "customer_address"  ,length = 255)
    private String customerAddress;

    @Column(name = "customer_salary"  )
    private Double customerSalary;

    @Column(name = "customer_nic"  ,length = 255)
    private String customerNIC;

    @Column(name = "active_status"  , columnDefinition = "TINYINT default 1")
    private boolean activeStatus;


    @Type(JsonType.class)
    @Column(name = "contact_numbers"  ,columnDefinition = "json")
    private ArrayList contactNumbers;

    public Customer(){

    }

    public Customer(int customerId, String customerName, String customerAddress, Double customerSalary, String customerNIC, boolean activeStatus, ArrayList contactNumbers) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.customerSalary = customerSalary;
        this.customerNIC = customerNIC;
        this.activeStatus = activeStatus;
        this.contactNumbers = contactNumbers;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public Double getCustomerSalary() {
        return customerSalary;
    }

    public String getCustomerNIC() {
        return customerNIC;
    }

    public boolean isActiveStatus() {
        return activeStatus;
    }

    public ArrayList getContactNumbers() {
        return contactNumbers;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public void setCustomerSalary(Double customerSalary) {
        this.customerSalary = customerSalary;
    }

    public void setCustomerNIC(String customerNIC) {
        this.customerNIC = customerNIC;
    }

    public void setActiveStatus(boolean activeStatus) {
        this.activeStatus = activeStatus;
    }

    public void setContactNumbers(ArrayList contactNumbers) {
        this.contactNumbers = contactNumbers;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", customerName='" + customerName + '\'' +
                ", customerAddress='" + customerAddress + '\'' +
                ", customerSalary=" + customerSalary +
                ", customerNIC='" + customerNIC + '\'' +
                ", activeStatus=" + activeStatus +
                ", contactNumbers=" + contactNumbers +
                '}';
    }

}