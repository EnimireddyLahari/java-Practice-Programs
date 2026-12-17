package com.Abstract;

public abstract class Restaurant {
	String name;
	String location;
	String item;
	public Restaurant(String name,String location,String item)
	{
		this.name=name;
		this.location=location;
		this.item=item;
	}
	public abstract void foodPreparation();
	public void order()
	{
		System.out.println("food ordered Successfully");
	}
	public void display()
	{
		System.out.println("restaurant name:"+name);
		System.out.println("location:"+location);
		System.out.println("item:"+item);
	}

}
