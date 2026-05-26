package thread;

public class DeadLock {

	 static final Object pen = new Object();
	    static final Object paper = new Object();

	    public static void main(String[] args) {

	        Thread student1 = new Thread(() -> {
	            synchronized (pen) {
	                System.out.println("Student 1 has pen");

	                synchronized (paper) {
	                    System.out.println("Student 1 has paper");
	                }
	            }
	        });

	        Thread student2 = new Thread(() -> {
	            synchronized (paper) {
	                System.out.println("Student 2 has paper");

	                synchronized (pen) {
	                    System.out.println("Student 2 has pen");
	                }
	            }
	        });

	        student1.start();
	        student2.start();
	    }
}
