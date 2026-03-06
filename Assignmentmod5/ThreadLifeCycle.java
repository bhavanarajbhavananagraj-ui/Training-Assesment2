package Assignmentmod5;


    class ThreadLifeCycle extends Thread
    {
        public void run()
        {
            System.out.println("Thread is running...");
        }

        public static void main(String args[])
        {
            ThreadLifeCycle t = new ThreadLifeCycle();

            System.out.println("Thread State after creation: " + t.getState());

            t.start();

            System.out.println("Thread State after start(): " + t.getState());
        }
    }

