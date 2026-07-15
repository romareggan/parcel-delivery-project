package com.parcel.parceldeliverysystem.controller;

import com.parcel.parceldeliverysystem.dto.CreateParcelRequest;
import com.parcel.parceldeliverysystem.dto.UpdateStatusRequest;
import com.parcel.parceldeliverysystem.model.Parcel;
import com.parcel.parceldeliverysystem.repository.ParcelRepository;
import com.parcel.parceldeliverysystem.services.ParcelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parcels")
@CrossOrigin(origins = "*")
public class ParcelController {
    private final ParcelService parcelService;
    private final ParcelRepository parcelRepository;

    public ParcelController(ParcelService parcelService, ParcelRepository parcelRepository) {
        this.parcelService = parcelService;
        this.parcelRepository = parcelRepository;
    }

    @PostMapping
    public ResponseEntity<Parcel> createParcel(@RequestBody CreateParcelRequest request) {
        return ResponseEntity.ok(parcelService.createParcel(request));
    }

    @GetMapping("/{trackingCode}")
    public ResponseEntity<Parcel> getByTrackingCode(@PathVariable String trackingCode) {
        return parcelRepository.findByTrackingCode(trackingCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{trackingCode}/status")
    public ResponseEntity<Parcel> updateStatus(@PathVariable String trackingCode,
                                               @RequestBody UpdateStatusRequest request) {
        return ResponseEntity.ok(parcelService.updateStatus(trackingCode, request.status));
    }
}