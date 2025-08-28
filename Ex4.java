package multithreading;

public class Ex4 extends Thread
{
	public void run()
	{
		for(int i=1; i<=5; i++)
		{
		
		System.out.println(i);	
		}
	}

	public static void main(String[] args) 
	{
		Ex4 t1 =new Ex4();
		Ex4 t2 =new Ex4();
		Ex4 t3 =new Ex4();
		t1.start();
		try
		{
			t1.join();
			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		t2.start();
		try 
		{
			System.out.println("Current Executing thread is:" +Thread.currentThread().getName());
			t2.join();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		t3.start();

		
	}

}
