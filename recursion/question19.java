// print the number of ways tp call the guest in your party ( either call then single or in pair ) number of guest are 4 .

public class question19
{
    public static int callguests(int n )
    {
        if(n <= 1)
        {
            return 1;
        }
        //single 
        int ways1 = callguests(n-1);
        //pair 
        int ways2 = (n-1)*callguests(n-2);
        return ways1 + ways2;

    }
public static void main(String[] args )
{
    int n = 4;
    System.out.println(callguests(n));
}
}
