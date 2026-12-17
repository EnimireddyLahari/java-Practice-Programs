package com.Abstract;

public class Auto extends Ride{
	public Auto(String driverName,int vehicleNumber,String pickupLocation,String dropLocation)
	{
		super(driverName,vehicleNumber,pickupLocation,dropLocation);
	}
	public void fareCal(int cal)
	{
		System.out.println("Fare Calculation:"+cal);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ride rd=new Bike("harish",1023,"jntu","Pragathi Nagar");
		rd.fareCal(70);
		rd.display();
		rd=new Car("venkat",2346,"miyapur","nijampet");
		rd.fareCal(150);
		rd.display();
		rd=new Auto("hemanth",5678,"guntur","prathipadu");
		rd.fareCal(100);
		rd.display();
		
		
		

	}

}
