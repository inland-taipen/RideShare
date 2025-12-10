package com.example.RideShare.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

import static org.springframework.data.mongodb.core.aggregation.Aggregation.*;

@Service
public class AnalyticsService {

    @Autowired private MongoTemplate mongoTemplate;

    // Aggregation: Group by Status and Count
    public List<Map> getRideStats() {
        Aggregation aggregation = newAggregation(
                group("status").count().as("totalRides"),
                project("totalRides").and("status").previousOperation()
        );

        AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, "rides", Map.class);
        return results.getMappedResults();
    }

    // Aggregation: Calculate Total Revenue (Completed rides)
    public Double getTotalRevenue() {
        Aggregation aggregation = newAggregation(
                match(org.springframework.data.mongodb.core.query.Criteria.where("status").is("COMPLETED")),
                group().sum("fare").as("totalRevenue")
        );

        AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, "rides", Map.class);
        if(!results.getMappedResults().isEmpty()){
            return Double.valueOf(results.getMappedResults().get(0).get("totalRevenue").toString());
        }
        return 0.0;
    }
}
