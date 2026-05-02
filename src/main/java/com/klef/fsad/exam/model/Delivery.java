package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "delivery")
public class Delivery 
{
    @Id
    private Long deliveryId;  // manually provided

    private String name;
    private String date;
    private String status;
    private String address;

    // Constructors
    public Delivery() {}

    public Delivery(Long deliveryId, String name, String date, String status, String address) {
        this.deliveryId = deliveryId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.address = address;
    }

    // Getters & Setters
    public Long getDeliveryId() { return deliveryId; }
    public void setDeliveryId(Long deliveryId) { this.deliveryId = deliveryId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}