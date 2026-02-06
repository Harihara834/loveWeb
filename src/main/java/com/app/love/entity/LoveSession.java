package com.app.love.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "love_sessions")
public class LoveSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // creator details
    private String yourName;
    private String partnerName;
    private String email;

    // payment control
    private boolean paid = false;

    // unique share link token
    @Column(unique = true)
    private String shareToken;

    // razorpay fields
    private String razorpayOrderId;
    private String razorpayPaymentId;

    // when page created
    private LocalDateTime createdAt = LocalDateTime.now();

    // optional: message
    @Column(length = 1000)
    private String loveMessage;

    // ---------- getters & setters ----------

    public Long getId() { return id; }

    public String getYourName() { return yourName; }
    public void setYourName(String yourName) { this.yourName = yourName; }

    public String getPartnerName() { return partnerName; }
    public void setPartnerName(String partnerName) { this.partnerName = partnerName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isPaid() { return paid; }
    public void setPaid(boolean paid) { this.paid = paid; }

    public String getShareToken() { return shareToken; }
    public void setShareToken(String shareToken) { this.shareToken = shareToken; }

    public String getRazorpayOrderId() { return razorpayOrderId; }
    public void setRazorpayOrderId(String razorpayOrderId) { this.razorpayOrderId = razorpayOrderId; }

    public String getRazorpayPaymentId() { return razorpayPaymentId; }
    public void setRazorpayPaymentId(String razorpayPaymentId) { this.razorpayPaymentId = razorpayPaymentId; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public String getLoveMessage() { return loveMessage; }
    public void setLoveMessage(String loveMessage) { this.loveMessage = loveMessage; }
}
