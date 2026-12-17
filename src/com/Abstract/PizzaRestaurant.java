package com.Abstract;

public class PizzaRestaurant extends Restaurant {
	public PizzaRestaurant(String name,String location,String item)
	{
		super(name,location,item);
		
		this.name=name;
		this.location=location;
		this.item=item;
	}
	public void foodPreparation()
	{
		System.out.println("Pizza prepared");
		
	}

}
