package com.example.crudSpringBootDemo;

public class BufferMain {
    public static void main(String[] args) {
        Bufferr buffer = new Bufferr();
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.produce(i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.consume();
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });


        producer.start();
        consumer.start();
    }
}











//We use while instead of if because the condition may change before the thread continues.
// while checks the condition again after wait(), preventing errors like adding to a full buffer or removing from an empty buffer.