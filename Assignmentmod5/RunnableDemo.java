package Assignmentmod5;


    class MyRunnable implements Runnable
    {
        public void run()
        {
            System.out.println("Thread is running using Runnable interface...");
        }
    }

    class RunnableDemo
    {
        public static void main(String args[])
        {
            MyRunnable r = new MyRunnable();
            Thread t = new Thread(r);
            t.start();   // start the thread
        }
    }

