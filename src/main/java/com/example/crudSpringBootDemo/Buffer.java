package com.example.crudSpringBootDemo;

import java.util.LinkedList;
import java.util.Queue;

class Buffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int CAPACITY = 5;

    public synchronized void produce(int item) throws InterruptedException {
        while (queue.size() == CAPACITY) {
            wait();
        }

        queue.add(item);
        System.out.println("Produced: " + item);

        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }

        int item = queue.remove();
        System.out.println("Consumed: " + item);

        notifyAll();

        return item;
    }
}