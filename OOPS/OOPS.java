// class Pen 
// {
//     String color ;
//     String type ;

//     public void write()
//     {
//         System.out.println("write something !");
//     }
//     public void PenInfo()
//     {
//         System.out.println("info of pen 1 is :-");
//         System.out.println("color ="+ this.color);
//         System.out.println("type= " + this.type);
//     }
    
//}
class Student 
{
    String name ;
    int age ;

    public void Printinfo()
    {
        System.out.println("name:-"+this .name);
        System.out.println("age:-"+this.age);
    }
    

// // parameterize constructors......  
//     Student(String name , int age) 
// {
// System.out.println("constructor called");
// this.name = name;
// this.age = age ;
// }
Student(Student s2) //copy constructor 
{
    this.name = s2.name ; 
    this.age= s2.age ;

}
Student(){

}
}


public class OOPS
{
public static void main (String []args )

{
//     Pen pen1 = new Pen();
//     pen1.color = "blue" ;
//     pen1.type  = "ball" ;

//     Pen pen2 = new Pen();
//     pen2.color = "black";
//     pen2.type = "Gel";
    
//     pen1.PenInfo();
//     pen2.PenInfo();
//     pen1.write();
//     pen2.write(); 
    
//  Student s1 = new Student("shivam" , 21) ;// parameterized constructors
  
Student s1 = new Student();
s1.name = "shivam ";
s1.age = 21 ;

Student s2 = new Student (s1);
s2.Printinfo();
}
}
 