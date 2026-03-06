package Assignment2;

    public class StringImmutableDemo
    {
        public static void main(String[] args)
        {
            String str = "Hello";
            System.out.println("Original String: " + str);

            // Trying to modify the string
            str.concat(" World");

            System.out.println("After concat: " + str);
        }
    }

