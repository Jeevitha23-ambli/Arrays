package TwoPointers;

import java.util.Arrays;

public class Square {
    //brute i square the elements of array and then sort

   
    public static void main(String[] args) {
        int arr[]={-7,-3,2,3,11};
        int[] res= new int[arr.length];
        int l=0;
        int r=arr.length-1;
         int i=arr.length-1;
        while(l<=r)
        {
            int lsq=arr[l]*arr[l];
            int rsq=arr[r]*arr[r];
           
            if(rsq>lsq)
            {
                res[i--]=rsq;
                r--;
            }
            else{
                
               res[i--]=lsq;
               l++;
             
            }

        }
    System.out.println(Arrays.toString(res));
    }
}
