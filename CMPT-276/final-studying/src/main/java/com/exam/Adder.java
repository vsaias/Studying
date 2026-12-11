package com.exam;

public class Adder implements Runnable {
    private Counter counter;
    private int value;

    Adder(Counter counter, int value) {
        this.counter = counter;
        this.value = value;
    }

    public void run() {
        counter.add(value);
    };
}
