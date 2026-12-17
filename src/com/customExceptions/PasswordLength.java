package com.customExceptions;

public class PasswordLength {
	public static void password(String password) 
	{
		if(password.isEmpty()||password.length()<8)
		{   
			throw new NullPointerException("String must be contain value");
		}
		System.out.println("login succesfull");
		
	}
	public static void main(String[] args) throws InvalidPasswprdException  {
		try {
		try {
			password("12hj567hj");
		}catch(NullPointerException e)
		{
			System.out.println(e.getMessage());
			throw new InvalidPasswprdException(e.getMessage(),e);
		}
		
		}catch (InvalidPasswprdException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("program finished");
		
	
		
	}

}
