package TwoPointers;

import java.util.HashMap;

public class Twosum {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,3};
        int target=7;
        int l=0;
        int r=arr.length-1;
        while(l<r)
        {
            if(arr[l]+arr[r]==target)
            {
                System.out.println("fount at indices: "+ l+" "+r);
                return;
            } 
            if(arr[l]+arr[r]>target)
            {
                r--;
            }else{
                l++;
            }
        }
    }
}

        