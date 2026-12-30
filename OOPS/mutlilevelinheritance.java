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
class EquilateralTriangle extends triangle 
{
    public void area(int l , int h)
    {
        System.out.println("area=" + 1/2 * l * h);
    } 
}

public class mutlilevelinheritance 
{
    public static void main(String[] args) {
        
    }
    
}
