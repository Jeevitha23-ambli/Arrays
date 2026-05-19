package TwoPointers;

import java.util.*;

public class RemovedupliIIbrute {
    public static void main(String[] args) {

        int arr[] = {0,0,1,1,1,1,2,2,2,3,3,4,4};

        List<Integer> res = new ArrayList<>();

        int c = 1;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]==arr[i-1])
            {
                c++;
            }
            else
            {
                c=1;
            }
            if(c<=2)
            {
                res.add(arr[i]);
            }
        }

        
        res.add(0, arr[0]);
         System.out.println(res);

    }
}