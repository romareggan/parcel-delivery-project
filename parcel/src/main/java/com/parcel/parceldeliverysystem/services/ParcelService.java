package com.parcel.parceldeliverysystem.services;

import com.parcel.parceldeliverysystem.dto.CreateParcelRequest;
//import com.parcel.model.*;
import com.parcel.parceldeliverysystem.model.*;
import com.parcel.parceldeliverysystem.repository.ParcelRepository;
import com.parcel.parceldeliverysystem.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ParcelService {
    private final ParcelRepository parcelRepository;
    private final PaymentRepository paymentRepository;

    public ParcelService(ParcelRepository parcelRepository, PaymentRepository paymentRepository) {
        this.parcelRepository = parcelRepository;
        this.paymentRepository = paymentRepository;
    }

    public Parcel createParcel(CreateParcelRequest req) {
        Parcel parcel = new Parcel();
        parcel.setTrackingCode(generateTrackingCode());
        parcel.setSenderName(req.senderName);
        parcel.setSenderPhone(req.senderPhone);
        parcel.setReceiverName(req.receiverName);
        parcel.setReceiverPhone(req.receiverPhone);
        parcel.setPickupLocation(req.pickupLocation);
        parcel.setDropoffLocation(req.dropoffLocation);
        parcel.setDescription(req.description);
        parcel.setWeightKg(req.weightKg);
        parcel.setStatus(ParcelStatus.PENDING);

        Parcel savedParcel = parcelRepository.save(parcel);

        Payment payment = new Payment();
        payment.setParcel(savedParcel);
        payment.setAmount(req.amount);
        payment.setPaymentMethod(req.paymentMethod);
        payment.setPayerPhoneNumber(req.senderPhone);

        if (req.paymentMethod == PaymentMethod.CASH) {
            payment.setStatus(PaymentStatus.PENDING); // collected on delivery
        } else {
            // MPESA path: no PIN prompt here, only marking pending for callback flow
            payment.setStatus(PaymentStatus.PENDING);
        }

        paymentRepository.save(payment);
        return savedParcel;
    }

    public String generateTrackingCode() {
        return "PKG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public Parcel updateStatus(String trackingCode, ParcelStatus status) {
        Parcel parcel = parcelRepository.findByTrackingCode(trackingCode)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));
        parcel.setStatus(status);
        return parcelRepository.save(parcel);
    }
}