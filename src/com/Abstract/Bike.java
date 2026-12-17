package com.Abstract;

public  class Bike extends Ride {
	public Bike(String driverName,int vehicleNumber,String pickupLocation,String dropLocation)
	{
		super(driverName,vehicleNumber,pickupLocation,dropLocation);
	}
	public void fareCal(int cal)
	{
		System.out.println("Fare Calculation:"+cal);
	}
	

}
