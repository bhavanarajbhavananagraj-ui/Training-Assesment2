package Assignmentmod5;

    class TryCatchFinallyDemo
    {
        public static void main(String args[])
        {
            int a = 20;
            int b = 0;

            try
            {
                int result = a / b;   // This will cause exception
                System.out.println("Result = " + result);
            }
            catch (ArithmeticException e)
            {
                System.out.println("Exception caught: Division by zero is not allowed.");
            }
            finally
            {
                System.out.println("Finally block always executes.");
            }

            System.out.println("Program continues after try-catch-finally.");
        }
    }

