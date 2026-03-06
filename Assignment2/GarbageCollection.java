package Assignment2;


    class GarbageCollection
    {
        protected void finalize()
        {
            System.out.println("Garbage collector called");
        }

        public static void main(String args[])
        {
            GarbageCollection obj = new GarbageCollection();
            obj = null;

            System.gc();
        }
    }

