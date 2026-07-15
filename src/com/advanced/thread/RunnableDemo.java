package com.advanced.thread;

class MyRunnable implements Runnable {

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(Thread.currentThread().getName() + " : " + i);

            try {

                Thread.sleep(1000);

            } catch (InterruptedException e) {

                e.printStackTrace();

            }

        }

    }

}
public class RunnableDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MyRunnable task = new MyRunnable();

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        thread1.setName("Thread-A");
        thread2.setName("Thread-B");

        thread1.start();
        thread2.start();
	}

}
