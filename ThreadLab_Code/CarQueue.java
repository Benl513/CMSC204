package threadLab;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CarQueue 
{
	private Random random = new Random();
	private Queue<Integer> queue;
	private Lock lock = new ReentrantLock();
	
	public CarQueue()
	{
		queue = new LinkedList<>();
		for(int i = 0; i < 5; i++)
		{
			queue.add(random.nextInt(4));
		}
	}
	
	public Integer deleteQueue()
	{
		lock.lock();
		try
		{
			if(queue.isEmpty())
			{
				return random.nextInt(4);
			}
			else
			{
				return queue.remove();
			}
		}
		finally
		{
			lock.unlock();
		}
		
	}
	
	public void addToQueue()
	{
		class QueueRunnable implements Runnable
		{
			public void run()
			{
				for(int i = 0; i < 50; i++)
				{
					lock.lock();
					try
					{
						queue.add(random.nextInt(4));
					}
					finally
					{
						lock.unlock();
					}
					
					try
					{
						Thread.sleep(200);
					}
					catch(InterruptedException e)
					{
						System.out.println("Interrupted");
					}
				}
			}
		}
		
		QueueRunnable runnable = new QueueRunnable();
		Thread thread = new Thread(runnable);
		
		thread.start();
	}
}
