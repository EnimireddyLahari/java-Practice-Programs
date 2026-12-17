package com.customExceptions;

public class InvalidPasswprdException extends Exception{
	
	public InvalidPasswprdException(String msg)
	{
		super(msg);
	}
	
	public InvalidPasswprdException(String msg,Throwable e)
	{
		super(msg,e);
	}
}
