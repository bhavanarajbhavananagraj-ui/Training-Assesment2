package Assignmentmod5;

    class Counter {
        int count = 0;

        synchronized void increment() {
            count++;
        }
    }

    public class CounterDemo {
        public static void main(String[] args) {

            Counter c = new Counter();

            c.increment();
            c.increment();

            System.out.println("Counter value: " + c.count);
        }
    }

