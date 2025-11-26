package com.ga.classes;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MBTA {

    // Subway lines HashMap
    private static final Map<String, List<String>> subwayLines = new HashMap<>() {{
        // Red subway Line stops
        put("Red", Arrays.asList(
                "South Station",
                "Park Street",
                "Kendall",
                "Central",
                "Harvard",
                "Porter",
                "Davis",
                "Alewife"
        ));

        // Green subway Line stops
        put("Green", Arrays.asList(
                "Government Center",
                "Park Street",
                "Boylston",
                "Arlington",
                "Copley",
                "Hynes",
                "Kenmore"
        ));

        // Orange subway Line stops
        put("Orange", Arrays.asList(
                "North Station",
                "Haymarket",
                "Park Street",
                "State",
                "Downtown Crossing",
                "Chinatown",
                "Back Bay",
                "Forest Hills"
        ));

    }};


    // Function to calculate stops between stations:
    public static int stopsBetweenStations(String startLine, String startStation, String endLine, String endStation) {

        // if same line, same station = 0 stops
        if(startLine.equals(endLine) && startStation.equals(endStation)) {
            return 0;
        }

        // if same line: calculate distance
        if(startLine.equals(endLine)) {
            List<String> line = subwayLines.get(startLine);
            int startIndx = line.indexOf(startStation);
            int endIndx = line.indexOf(endStation);

            if(endIndx > startIndx) {
                return endIndx - startIndx;
            } else {
                return startIndx - endIndx;
            }
        }

        // if different lines: rider switch lines at Park Street
        List<String> startLineStops = subwayLines.get(startLine);
        List<String> endLineStops = subwayLines.get(endLine);

        int startIndx = startLineStops.indexOf(startStation);
        int parkStreetStartIndx = startLineStops.indexOf("Park Street");
        int parkStreetEndIndx = endLineStops.indexOf("Park Street");
        int endIndx = endLineStops.indexOf(endStation);

        // distance from start station to Park Street on start line:
        int distanceToParkStreet;
        if(parkStreetStartIndx > startIndx) {
            distanceToParkStreet = parkStreetStartIndx - startIndx;
        } else {
            distanceToParkStreet = startIndx - parkStreetStartIndx;
        }


        // distance from Park Street to end station on end line
        int distanceFromParkStreet;
        if(endIndx > parkStreetEndIndx) {
            distanceFromParkStreet = endIndx - parkStreetEndIndx;
        } else {
            distanceFromParkStreet = parkStreetEndIndx - endIndx;
        }

        return distanceToParkStreet + distanceFromParkStreet;


    }


}
