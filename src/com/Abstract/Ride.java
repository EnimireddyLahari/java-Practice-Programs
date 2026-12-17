package com.Abstract;

public abstract class Ride {
	String driverName;
	int vehicleNumber;
	String pickupLocation;
	String dropLocation;
	public Ride(String driverName,int vehicleNumber,String pickupLocation,String dropLocation)
	{
		this.driverName=driverName;
		this.vehicleNumber=vehicleNumber;
		this.pickupLocation=pickupLocation;
		this.dropLocation=dropLocation;
	}
	public abstract void fareCal(int cal);
	public void display()
	{
		System.out.println("Driver name:"+driverName);
		System.out.println("Vehicle number:"+vehicleNumber);
		System.out.println("pick up Location:"+pickupLocation);
		System.out.println("Drop Location:"+dropLocation);
		
	}
	

}
