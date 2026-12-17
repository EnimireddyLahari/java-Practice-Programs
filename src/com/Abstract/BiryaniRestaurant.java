package com.Abstract;

public class BiryaniRestaurant extends Restaurant{
	public BiryaniRestaurant(String name,String location,String item)
	{
		super(name,location,item);
		this.name=name;
		this.location=location;
		this.item=item;
	}
	public void foodPreparation()
	{
		System.out.println("Biryani prepared");
		
	}

}
