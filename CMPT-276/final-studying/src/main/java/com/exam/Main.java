package com.exam;

public class Main {
    public static void main(String[] args) {


        // MultithreadPrint
            // for (int threadCount = 0; threadCount < 5; threadCount++) {
            //     Thread x1 = new MultithreadPrint(threadCount);
            //     x1.start();
            // }


        // Concurrency Lecture Example
        com.exam.Counter counter = new com.exam.Counter();

        // creates 2 Adder instances, 
        // which have 'run' method from implementing runnable (task)
        Adder add2 = new Adder(counter, 2);
        Adder add3 = new Adder(counter, 3);

        // actually sets up their threads (worker who does task aka run())
        Thread thread1 = new Thread(add2);
        Thread thread2 = new Thread(add3);

        // begins new threads of execution 
        // aka actually creates new threads
        thread1.start();
        thread2.start();

        try {
            thread1.join();
            counter.report();
            Thread.sleep(1000);

            thread2.join();
            counter.report();
        } catch (Exception e) {}
    }
}