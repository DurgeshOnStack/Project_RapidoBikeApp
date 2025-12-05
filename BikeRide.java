package com.RapidoApp;

public class BikeRide extends Ride {
	protected double costPerKm=10.0;
	BikeRide(String customerName, String rideId,double distanceKm){
		super(customerName,rideId,distanceKm);
	}
public void calculateFare() {
	double bikeRideFare = distanceKm * costPerKm;
	System.out.println("Final Bike Ride Fare: Rs "+bikeRideFare);
}
}
