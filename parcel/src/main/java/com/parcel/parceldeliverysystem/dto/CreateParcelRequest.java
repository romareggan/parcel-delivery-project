package com.parcel.parceldeliverysystem.dto;

import com.parcel.parceldeliverysystem.model.PaymentMethod;
import java.math.BigDecimal;

public class CreateParcelRequest {
    public String senderName;
    public String senderPhone;
    public String receiverName;
    public String receiverPhone;
    public String pickupLocation;
    public String dropoffLocation;
    public String description;
    public BigDecimal weightKg;
    public BigDecimal amount;
    public PaymentMethod paymentMethod;
    public BigDecimal shippingAmount;
}