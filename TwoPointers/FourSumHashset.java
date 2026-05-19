package TwoPointers;

import java.util.*;

public class FourSumHashset {
    public static void main(String[] args) {
        int arr[]={1,0,-1,0,-2,2};
        Arrays.sort(arr);
        int t=0;
        //int t=arr[i]+arr[j]+arr[k]+arr[l]
        //arr[i]+arr[j]+arr[k]+arr[l]=0
        //t=-(arr[i]+arr[j])
        //t+arr[k]+arr[l]=0
        //seen=t-arr[k];
        for(int i=0;i<=arr.length-4;i++)
        {
            for(int j=i+1;j<arr.length-3;j++)
            { 
                HashSet<Integer> h= new HashSet<>();
                for(int k=j+1;k<arr.length;k++)
                {
                     int need=t-arr[i]-arr[j]-arr[k];

                     if(h.contains(need))
                     {
                        System.out.println(arr[i]+" "+arr[j]+" "+arr[k]+" "+need);
                      }
                      h.add(arr[k]);
                }
            }
        }
        
    }
}
