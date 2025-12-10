package com.example.RideShare.models;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "rides")
public class Ride {
    @Id
    private String id;
    private String passengerId;
    private String driverId;
    private String pickupLocation;
    private String dropLocation;
    private Double fare;
    private String status; // REQUESTED, ACCEPTED, COMPLETED
    private LocalDateTime createdTime;
}