package Assignment2;

    class StringDemo
    {
        public static void main(String args[])
        {
            // String (Immutable)
            String s = "Hello";
            s = s.concat(" World");
            System.out.println("String: " + s);

            // StringBuffer (Mutable, Thread Safe)
            StringBuffer sbf = new StringBuffer("Hello");
            sbf.append(" World");
            System.out.println("StringBuffer: " + sbf);

            // StringBuilder (Mutable, Not Thread Safe)
            StringBuilder sbd = new StringBuilder("Hello");
            sbd.append(" World");
            System.out.println("StringBuilder: " + sbd);
        }
    }

