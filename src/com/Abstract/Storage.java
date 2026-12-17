package com.Abstract;

public abstract class Storage {
	String accountName;
	//double usedStorage;
	String userName;
	//double totalStorage;
	
	public Storage(String accountName,String userName)
	{
		this.userName=userName;
		this.accountName=accountName;
		//this.usedStorage=usedStorage;
		//this.totalStorage=totalStorage;
		//this.availabaleStorage=availabaleStorage;
	}
	public abstract void Service();
	public void Storage(double usedStorage,double totalStorage)
	{
		double availabaleStorage=totalStorage-usedStorage;
		System.out.println("Total Storage:"+totalStorage);
		System.out.println("Used storage:"+usedStorage);
		System.out.println("Avaialabale Balance:"+availabaleStorage);
		
		
	}
	
	public void display()
	{
		System.out.println("-------------------------------");
		System.out.println("User Name:"+userName);
		System.out.println("account Name:"+accountName);
		
		
	}

}
