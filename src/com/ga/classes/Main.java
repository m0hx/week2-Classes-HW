package com.ga.classes;

public class Main {
    public static void main(String[] args) {
        // test
        System.out.println(MBTA.stopsBetweenStations("Red", "Alewife", "Red", "Alewife")); // 0 stops
        System.out.println(MBTA.stopsBetweenStations("Red", "Alewife", "Red", "South Station")); // 7 stops
        System.out.println(MBTA.stopsBetweenStations("Red", "South Station", "Green", "Kenmore")); // 6 stops
    }
}
