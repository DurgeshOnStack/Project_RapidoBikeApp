package com.RapidoApp;

public class AutoRide extends Ride {
	protected double baseFare = 30.0;
	protected double costPerKm = 12.0;
	AutoRide(String customerName, String rideId,double distanceKm){
		super(customerName,rideId,distanceKm);
	}
	public void calculateFare() {
		double autoRideFare = baseFare + (distanceKm * costPerKm);
		System.out.println("Final Auto Ride Fare: Rs "+autoRideFare);
	}
}
