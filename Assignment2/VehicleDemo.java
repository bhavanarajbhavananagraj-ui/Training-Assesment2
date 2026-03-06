package Assignment2;

    interface Vehicle
    {
        void start();   // abstract method
    }

    // Car class implementing the interface
    class Car implements Vehicle
    {
        public void start()
        {
            System.out.println("Car starts with a key or button.");
        }
    }

    // Main class
    public class VehicleDemo
    {
        public static void main(String[] args)
        {
            Car c = new Car();
            c.start();
        }
    }

