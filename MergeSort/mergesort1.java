class mergersort1
{
    public static void divide (int arr[],int si,int ei)
    {
        //base case 
        if (si>=ei)
        {
        return ;
        }
        //find middle 
         int mid = si + (ei-si)/2;
         //divide left half
         divide(arr , si , mid);
         //divide right half
         divide (arr , mid+1 , ei);
         //merge both halves 
         merge(arr , si , mid , ei );
    }
    public static void merge (int arr[] , int si , int mid , int ei )
    {
        int temp [] =new int [ei-si+1];
        int i =si;
        int j = mid +1;
        int k = 0;
        // compare and merge
        while (i<= mid && j <=ei)
        {
            if (arr[i] < arr[j])
            {
                temp[k] = arr[i];
                i++;
            }
            else  
            {
                temp[k]=arr[j];
                j++;
            }
            k++;
        }

            //copy remaningh left elements 
            while (i<=mid)
            {
                temp[k] =arr[i];
                i++;
                k++;

            }
            //copy remaning right elements
            while(j<=ei)
            {
                temp[k]= arr[j];
                j++;
                k++;

            }
            //copy temp back to original array
            for (k=0,i=si; k<temp.length ; k++,i++)
            {
                arr[i] = temp [k];

            }
        }
    public static void main(String args[])
  {
    int arr[] = {6,3,8,2 };
    divide(arr , 0 , arr.length-1);
    for ( int i=0 ; i<arr.length ;i++)
    {
        System.out.println(arr[i]+" ");
    }
  }
}
    