package com.example.crudSpringBootDemo;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;

class Bufferr {
    private final BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

    public synchronized void produce(int item) throws InterruptedException {
        queue.put(item);
        System.out.println("Produced: " + item);
    }

    public synchronized int consume() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        int item = queue.take();
        System.out.println("Consumed: " + item);
        return item;
    }
}