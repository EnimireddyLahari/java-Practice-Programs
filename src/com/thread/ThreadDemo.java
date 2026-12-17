package com.thread;
class MyThread extends Thread{
	public void run()
	{
		for(int i=0;i<5;i++)
		{
			
			System.out.println(Thread.currentThread().getName()+"="+i);
		}
		
	}
}
class MyThread1 implements Runnable
{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("welcome thread concept");
		System.out.println("current thread is"+Thread.currentThread().getName());
		
	}
	
}
public class ThreadDemo {
	public static void main(String[] args) throws InterruptedException {
//		//new thread using new kayword
//		MyThread my=new MyThread();
//		MyThread my1=new MyThread();
//		//System.out.println(my.getState());
//		//to start
//		my.start();
//		my1.start();
//		my.setName("first thread");
//		my1.setName("second thread");
//		//System.out.println(my.getState());
//	my.run();
//		System.out.println(Thread.currentThread().getName());
		MyThread1 mt1=new MyThread1();
		//create new thread
		Thread t1=new Thread(mt1," ram");
		Thread t2=new Thread(mt1," sam");
		t1.start();
		Thread.sleep(1000);
		t2.start();
		
	}

}
