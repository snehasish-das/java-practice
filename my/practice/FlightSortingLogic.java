package javapractice.my.practice;

import java.util.ArrayList;

public class FlightSortingLogic {
    static class Flight{
        int distance, rating;
        double price;

        Flight(int distance, int rating, double price){
            this.distance = distance;
            this.rating = rating;
            this.price = price;
        }
        
        @Override
        public String toString() {
            return ("{Price:"+this.price+"|Distance:"+this.distance+"|Rating:"+this.rating+"}");
        }
    }

    static ArrayList<Flight> sort(ArrayList<Flight> flights, String sortParam, String method){
        for(int i = 0; i<flights.size(); i++) {
            for(int j=1; j<flights.size(); j++) {
                if (sortParam.equalsIgnoreCase("Distance")) {
                    if (method.equalsIgnoreCase("ASC")) {
                        if (flights.get(j).distance < flights.get(i).distance) {
                            Flight tempFlight = flights.get(i);
                            flights.set(i, flights.get(j));
                            flights.set(j, tempFlight);
                        }
                    } else {
                        if (flights.get(j).distance > flights.get(i).distance) {
                            Flight tempFlight = flights.get(i);
                            flights.set(i, flights.get(j));
                            flights.set(j, tempFlight);
                        }
                    }
                } else if (sortParam.equalsIgnoreCase("Rating")) {
                    if (method.equalsIgnoreCase("ASC")) {
                        if (flights.get(j).rating < flights.get(i).rating) {
                            Flight tempFlight = flights.get(i);
                            flights.set(i, flights.get(j));
                            flights.set(j, tempFlight);
                        }
                    } else {
                        if (flights.get(j).rating > flights.get(i).rating) {
                            Flight tempFlight = flights.get(i);
                            flights.set(i, flights.get(j));
                            flights.set(j, tempFlight);
                        }
                    }
                } else if (sortParam.equalsIgnoreCase("Price")) {
                    if (method.equalsIgnoreCase("ASC")) {
                        if (flights.get(j).price < flights.get(i).price) {
                            Flight tempFlight = flights.get(i);
                            flights.set(i, flights.get(j));
                            flights.set(j, tempFlight);
                        }
                    } else {
                        if (flights.get(j).price > flights.get(i).price) {
                            Flight tempFlight = flights.get(i);
                            flights.set(i, flights.get(j));
                            flights.set(j, tempFlight);
                        }
                    }
                }
            }
        }
        return flights;
    }

    public static void main(String[] args) {
        ArrayList<Flight> flights = new ArrayList<>();
        flights.add(new Flight(500,5,999));
        flights.add(new Flight(200,4,799));
        flights.add(new Flight(300,3,899));
        flights.add(new Flight(400,2,1299));
        System.out.println("Sorted Array base on Distance ASC:\n"+ sort(flights,"Distance","ASC"));
        System.out.println("Sorted Array base on Distance DESC:\n"+ sort(flights,"Distance","DESC"));
        System.out.println("Sorted Array base on Price ASC:\n"+ sort(flights,"Price","ASC"));
        System.out.println("Sorted Array base on Price DESC:\n"+ sort(flights,"Price","DESC"));
        System.out.println("Sorted Array base on Rating ASC:\n"+ sort(flights,"Rating","ASC"));
        System.out.println("Sorted Array base on Rating DESC:\n"+ sort(flights,"Rating","DESC"));
    }
}
