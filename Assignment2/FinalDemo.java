package Assignment2;

final class A
{
    void display()
    {
        System.out.println("This is a final class");
    }
}

class FinalDemo
{
    public static void main(String args[])
    {
        A obj = new A();
        obj.display();
    }
}