package Assignmentmod5;

    class ArithmeticExceptionDemo
    {
        public static void main(String args[])
        {
            int a = 10;
            int b = 0;

            try
            {
                int result = a / b;   // This will cause ArithmeticException
                System.out.println("Result = " + result);
            }
            catch (ArithmeticException e)
            {
                System.out.println("Arithmetic Exception occurred: Division by zero is not allowed.");
            }

            System.out.println("Program continues after exception handling.");
        }
    }

