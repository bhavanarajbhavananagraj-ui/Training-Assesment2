package Assignmentmod5;

    class MyException extends Exception
    {
        MyException(String message)
        {
            super(message);
        }
    }

    class CustomExceptionDemo
    {
        public static void main(String args[])
        {
            int age = 16;

            try
            {
                if(age < 18)
                {
                    throw new MyException("Age must be 18 or above.");
                }
                else
                {
                    System.out.println("Eligible.");
                }
            }
            catch(MyException e)
            {
                System.out.println("Custom Exception: " + e.getMessage());
            }
        }
    }

