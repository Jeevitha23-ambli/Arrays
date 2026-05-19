package TwoPointers;

import java.util.Arrays;

public class RemoveElements {
    //brute:create new array and cpoy the elemts != val
    public static void main(String[] args) {
        int arr[]={0,1,2,2,3,0,4,2,2,2};
            //    {0,1,3,0,4,0,}
      
        int val=2;
        int j=0;

      for(int i=0;i<arr.length;i++)
      {
        if(arr[i]!=val)
        {
            arr[j++]=arr[i];
        }
      }

     System.out.println(Arrays.toString(Arrays.copyOf(arr,j)));

    }
}
