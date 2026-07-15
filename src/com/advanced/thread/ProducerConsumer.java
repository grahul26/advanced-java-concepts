package com.advanced.thread;

class SharedResource {

    private int data;
    private boolean available = false;

    public synchronized void produce(int value) {

        while (available) {

            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        data = value;
        available = true;

        System.out.println("Produced : " + data);

        notify();

    }

    public synchronized void consume() {

        while (!available) {

            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        System.out.println("Consumed : " + data);

        available = false;

        notify();

    }

}
public class ProducerConsumer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SharedResource resource = new SharedResource();

        Thread producer = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                resource.produce(i);

            }

        });

        Thread consumer = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                resource.consume();

            }

        });

        producer.start();
        consumer.start();

	}

}
