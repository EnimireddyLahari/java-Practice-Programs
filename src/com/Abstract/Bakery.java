package com.Abstract;

public class Bakery extends Restaurant{
	public Bakery(String name,String location,String item)
	{
		super(name,location,item);
		this.name=name;
		this.location=location;
		this.item=item;
	}
	public void foodPreparation()
	{
		System.out.println("Cakes prepared");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Restaurant re=new PizzaRestaurant("pizza world","hyderabad","pizza");
			re.display();
			re.foodPreparation();
			re=new BiryaniRestaurant("chillis","guntur","Chicken Biryani");
			
			re.display();
			re.foodPreparation();
			re=new Bakery("bangolore Bakery","vijayawada","Cake");
			
			re.display();
			re.foodPreparation();
			

	}

}
