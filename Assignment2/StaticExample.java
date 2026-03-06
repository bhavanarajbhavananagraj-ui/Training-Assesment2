package Assignment2;
    class StaticDemo
    {
        static int count = 0;   // static variable

        StaticDemo()
        {
            count++;   // increment count whenever object is created
        }

        static void display()   // static method
        {
            System.out.println("Number of objects created: " + count);
        }
    }

    public class StaticExample
    {
        public static void main(String[] args)
        {
            StaticDemo obj1 = new StaticDemo();
            StaticDemo obj2 = new StaticDemo();
            StaticDemo obj3 = new StaticDemo();

            StaticDemo.display();   // calling static method
        }
    }


