package com.exam;

public class MultithreadPrint extends Thread {

    private int threadNumber;

    public MultithreadPrint (int threadNumber) {
        this.threadNumber = threadNumber;
    }

    @Override
    public void run() {
        for (int i = 10; i > 0; i--) {
            System.out.println(i + " from thread: " + threadNumber);

            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.err.println(e);
            }
        }
    }


}
