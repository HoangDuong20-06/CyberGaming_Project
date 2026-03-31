package org.example.util;

import java.time.Duration;
import java.time.LocalDateTime;

public class TimeUtil {
    public static long calculateMinutes(LocalDateTime start, LocalDateTime end){
        return Duration.between(start,end).toMinutes();
    }
    public static double calculateCost(LocalDateTime start, LocalDateTime end, double pricePerHour){
        long minutes = calculateMinutes(start,end);
        return (minutes / 60.0) * pricePerHour;
    }
}
