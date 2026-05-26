package thread;

class one extends Thread {
	@Override
	public void run() {
		System.out.println("Thread 1 is running");
	}
}

public class MyThread {
	public static void main(String[] args) {

		one t1 = new one();

		t1.start();
	}
}
