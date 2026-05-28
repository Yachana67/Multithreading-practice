package thread;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

//Custom lock--- Explicit Lock
class Counter {
	int count = 0;

	Lock lock = new ReentrantLock();

	public void increment() {
		lock.lock(); //grab the lock first

		try {
			count++;
		} finally {
			lock.unlock(); // release lock
		}
	}
}
public class LockExample {
	public static void main(String[] args) throws InterruptedException {

		Counter c = new Counter();
		
		Thread t1=new Thread(()->
		{
			for(int i=0;i<1000;i++)
			{
				c.increment();
			}
		});
		Thread t2=new Thread(()->
		{
			for(int i=0;i<1000;i++)
			{
				c.increment();
			}
		});
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		
		System.out.println("count is "+c.count);
	}
}
