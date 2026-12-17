package com.Abstract;

public class GoogleDrive extends Storage{
	public GoogleDrive(String accountName,String userName)
	{
		super(accountName,userName);
	}
	public void Storage(double usedStorage,double totalStorage)
	{
		double availabaleStorage=totalStorage-usedStorage;
		System.out.println("Total Storage:"+totalStorage);
		System.out.println("Used storage:"+usedStorage);
		System.out.println("Avaialabale Balance:"+availabaleStorage);
		
		
	}
	public  void Service()
	{
		System.out.println("File uploaded successfully");
		System.out.println("Java.pdf downloaded successfully");
		System.out.println("Google Drive synchronization using Google Sync");
		System.out.println("Google Drive handles backup using Google Backup");
	}
	

}
