package com.Abstract;

public class Onedrive extends Storage{
	public Onedrive(String accountName,String userName)
	{
		super(accountName,userName);
	}
	public void Storage(double usedStorage,double totalStorage)
	{
		double availabaleStorage=totalStorage-usedStorage;
		System.out.println("Total Storage:"+totalStorage);
		System.out.println("Used storage:"+usedStorage);
		System.out.println("Avaialabale Storage :"+availabaleStorage);
		
		
	}
	public  void Service()
	{
		System.out.println("File uploaded successfully");
		//System.out.println("Java.pdf downloaded successfully");
		System.out.println("OneDrive synchronization using Microsoft Sync");
		System.out.println("OneDrive handles backup using Microsoft Backup");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Storage sc=new GoogleDrive("Google Drive","Ram");
		sc.display();
		sc.Storage(40.0,150.0);
		sc.Service();
		sc=new Onedrive("Onedrive","seetha");
		sc.display();
		sc.Storage(60.0,160.0);
		sc.Service();
		sc=new DropBox("DropBox","lakshman");
		sc.display();
		sc.Storage(50.0,200.0);
		sc.Service();
		
		

	}

}
