package com.example.RideShare.controller;


import com.example.RideShare.models.Ride;
import com.example.RideShare.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    @Autowired private RideService rideService;

    // Passenger requests a ride
    @PostMapping("/request")
    public Ride requestRide(@RequestBody Ride ride, @AuthenticationPrincipal UserDetails userDetails) {
        // In a real app, fetch User ID from DB using userDetails.getUsername()
        // Here assuming username is the ID for simplicity, or inject ID logic
        return rideService.createRide(ride, userDetails.getUsername());
    }

    // Driver views available rides
    @GetMapping("/available")
    public List<Ride> getAvailableRides() {
        return rideService.getAvailableRides();
    }

    // Driver accepts a ride
    @PutMapping("/{id}/accept")
    public Ride acceptRide(@PathVariable String id, @AuthenticationPrincipal UserDetails userDetails) {
        return rideService.acceptRide(id, userDetails.getUsername());
    }

    // Driver completes a ride
    @PutMapping("/{id}/complete")
    public Ride completeRide(@PathVariable String id) {
        return rideService.completeRide(id);
    }
}