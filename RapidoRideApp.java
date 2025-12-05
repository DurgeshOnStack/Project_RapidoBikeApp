package com.RapidoApp;
import java.util.Scanner;
public class RapidoRideApp {
public static void main(String[]args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Choose Ride Type:\n"
			+ "1.Bike Ride\n"
			+ "2.Auto Ride\n"
			+ "3.Premium Bike Ride");
	int rideType=Integer.parseInt(sc.nextLine());
	System.out.println("Enter Customer Name: ");
	String customerName=sc.nextLine();
	System.out.println("Enter Ride ID: ");
	String rideID=sc.nextLine();
	System.out.println("Enter Distance: ");
	double distance=Double.parseDouble(sc.nextLine());
	if(rideType>0 && rideType<4) {
		BikeRide bikeride=new BikeRide(customerName,rideID,distance);
		AutoRide autoride=new AutoRide(customerName,rideID,distance);
		PremiumBikeRide premiumbikeride=new PremiumBikeRide(customerName,rideID,distance);
		switch(rideType) {
		case 1:
			System.out.println(bikeride.displayRideDetails());
			bikeride.calculateFare();
			break;
		case 2:
			System.out.println(autoride.displayRideDetails());
			autoride.calculateFare();
			break;
		case 3:
			System.out.println(premiumbikeride.displayRideDetails());
			premiumbikeride.calculateFare();
			break;
		}
		}
	else {
		System.out.println("Enter a vailid Input!");
		System.exit(0);
	}
}
}
