package com.RapidoApp;

public class PremiumBikeRide extends Ride {
	protected double costPerKm = 18.0;
	protected double convenienceFee = 25.0;
	protected double minimumDistance = 3.0;
	PremiumBikeRide(String customerName, String rideId,double distanceKm){
		super(customerName,rideId,distanceKm);
	}
	public void calculateFare() {
		if(distanceKm <3) {
			System.out.println("Premium rides require a minimum distance of 3 km.");
			System.exit(0);
		}
		else {
			double premiumBikeRideFare = (distanceKm * costPerKm) + convenienceFee;
			System.out.println("Final Premium Bike Ride Fare: Rs "+premiumBikeRideFare);
		}
	}
}
