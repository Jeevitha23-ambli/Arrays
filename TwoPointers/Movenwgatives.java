package TwoPointers;

import java.util.Arrays;

public class Movenwgatives {
    public static void main(String[] args) {
        
        int[] arr={1, -1, 3, 2, -7, -5, 11, 6};
        int res[]=new int[arr.length];
        int i=0;
        for(int j=0;j<arr.length;j++)
        {
            if(arr[j]>0)
            {
                res[i++]=arr[j];
            }
        }
       int j=0;
    while(j<arr.length)
    {
        if(arr[j]<0)
        {
          res[i++]=arr[j];
        }
        j++;
    }
        
        System.out.println(Arrays.toString(res));

    }
}
