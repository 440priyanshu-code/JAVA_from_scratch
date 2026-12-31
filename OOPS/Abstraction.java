abstract class Animal
{
    abstract void walk();
}

class Horse extends Animal
{
     public void walk()
{
    System.out.println("walks on 4 legs");
}
}

class Chickens extends Animal {
    public void walk()
    {
        System.out.println("walks on 2 legs");
    }
} 
public class Abstraction
{
    public static void main(String[] args) {
        Horse horse = new Horse();
        horse.walk();
    }
}