package Assignmentmod5;

    class ThrowsDemo
    {
        static void divide() throws ArithmeticException
        {
            int a = 10;
            int b = 0;
            int result = a / b;   // may cause exception
            System.out.println("Result = " + result);
        }

        public static void main(String args[])
        {
            try
            {
                divide();
            }
            catch(ArithmeticException e)
            {
                System.out.println("Exception caught: Division by zero.");
            }
        }
    }

