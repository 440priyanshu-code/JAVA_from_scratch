class shape 
{
    public void area ( )
    {
        System.out.println("displays area");
    }
} 

class triangle extends shape
{
    public void area(int l , int h)
    {
        System.out.println("area=" + 1/2 * l * h);
    } 
}
class  circle extends shape 
{
    public void area ( int r)
    {
        System.out.println(3.14*r*r);
    }
}

public class hierarchialinheritance 
{
 public static void main(String[] args) 
 {
     
 }   
}
