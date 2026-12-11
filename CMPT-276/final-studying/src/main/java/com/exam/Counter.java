package com.exam;

public class Counter {

    public Counter() {}
    
    private long count = 0;

    public void add(int value) {
        long temp = count + value;
        count = temp;
    }

    public void report() {
        System.out.println("count = " + count);
    }
}
