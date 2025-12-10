package com.example.RideShare.service;



import com.example.RideShare.models.Ride;
import com.example.RideShare.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RideService {

    @Autowired private RideRepository rideRepository;

    public Ride createRide(Ride ride, String passengerId) {
        ride.setPassengerId(passengerId);
        ride.setStatus("REQUESTED");
        ride.setCreatedTime(LocalDateTime.now());
        return rideRepository.save(ride);
    }

    public List<Ride> getAvailableRides() {
        return rideRepository.findByStatus("REQUESTED");
    }

    @Transactional
    public Ride acceptRide(String rideId, String driverId) {
        Ride ride = rideRepository.findById(rideId).orElseThrow(() -> new RuntimeException("Ride not found"));
        if (!"REQUESTED".equals(ride.getStatus())) {
            throw new RuntimeException("Ride already taken");
        }
        ride.setDriverId(driverId);
        ride.setStatus("ACCEPTED");
        return rideRepository.save(ride);
    }

    public Ride completeRide(String rideId) {
        Ride ride = rideRepository.findById(rideId).orElseThrow(() -> new RuntimeException("Ride not found"));
        ride.setStatus("COMPLETED");
        return rideRepository.save(ride);
    }
}
