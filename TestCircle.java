package Lessons.Constructor.Circle3EqualsMethod;

public class TestCircle
{
    public static void main(String[]args)
    {
        Circle myCircle = new Circle(1);
        Circle yourCircle = new Circle(10);

        System.out.println (myCircle == yourCircle); //The comparison operator compares memory address only

        myCircle = yourCircle; // here myCircle inherits the memory address of your circle.
        System.out.println (myCircle == yourCircle);
    }
}




