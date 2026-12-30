class Student 
{
    String name;
    int age;
// function Overloading... 
//same functions with different parameters of diiferent data types 
    public void printinfo(String name)
    {
     System.out.println(name);
    }
    public void printinfo(int age)
    {
        System.out.println(age);
    }
    public void printinfo(String name , int age )//different no.of arguments to avoid compile time errors
    {
        System.out.println(name + " " + age );
    }
}

public class Polymorphisms
{
    public static void main(String[] args) 
    {
    Student s1 = new Student();
    s1.name = "Shivam";
    s1.age = 21;
    s1.printinfo(s1.name);
    s1.printinfo(s1.age);
     
  }
} 
