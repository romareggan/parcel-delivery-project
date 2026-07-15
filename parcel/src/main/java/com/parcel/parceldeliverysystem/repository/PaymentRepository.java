package com.parcel.parceldeliverysystem.repository;

import com.parcel.parceldeliverysystem.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}