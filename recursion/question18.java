

public class question18 {
    public static int PlaceTiles(int n , int m )
    {

        if ( n == m ){
            return 2 ;
        }
        if ( n < m ){
            return 1;
        }
        //vertical 
        int verticalplacement = PlaceTiles(n-m, m);
        //horizontal
        int horizontalplacement = PlaceTiles(n-1, m);
        return verticalplacement + horizontalplacement;
    }
    public static void main(String[] args)
    {
        int n =3, m=3;
        System.out.println(PlaceTiles(n, m));
    }
}
