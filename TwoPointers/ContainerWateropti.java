package TwoPointers;

import java.util.Arrays;

public class ContainerWateropti {
    //“Width always decreases, so improve height by moving smaller side”
    public static void main(String[] args) {
        int max=Integer.MIN_VALUE;
        int arr[]={5,4,3,2,1};
        
        int l=0;
        int r=arr.length-1;
        int a=0;
        while(l<r)
        {
           a=Math.min(arr[l],arr[r])*(r-l);
           max=Math.max(max,a);
            if(arr[l]<arr[r])
            {
               
                l++;
            }
            else
            {
               r--;
            }

        }
        System.out.println(max);
    }
}
