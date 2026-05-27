package com.sheconnect.model;

import java.sql.Timestamp;

public class SupportRequest {

    private int id;
    private String referenceId;
    private String name;
    private String email;
    private String phone;
    private String category;
    private String message;
    private String status;
    private Timestamp submittedAt;

    public SupportRequest() {
    }

    public SupportRequest(int id, String referenceId, String name, String email, String phone,
                          String category, String message, String status, Timestamp submittedAt) {
        this.id = id;
        this.referenceId = referenceId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.category = category;
        this.message = message;
        this.status = status;
        this.submittedAt = submittedAt;
    }

    public SupportRequest(String referenceId, String name, String email, String phone,
                          String category, String message, String status) {
        this.referenceId = referenceId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.category = category;
        this.message = message;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public Timestamp getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(Timestamp submittedAt) {
        this.submittedAt = submittedAt;
    }
}