package TwoPointers;
import java.util.*;
public class FourSumOpti {
    public static void main(String[] args) {
        int[] arr={1,0,-1,0,-2,2};
        Arrays.sort(arr);
        int t=0;
        int s=0;
        for(int i=0;i<arr.length-3;i++)
        {
             if(i>0 && arr[i]==arr[i-1]) continue;
            for(int j=i+1;j<arr.length-2;j++)
            {
                if(j>i+1 && arr[j]==arr[j-1]) continue;
                int l=j+1;
                int r=arr.length-1;
                while(l<r)
                {
                   s=arr[i]+arr[j]+arr[l]+arr[r];
                   if(s==t)
                   {
                     System.out.println(arr[i]+" "+arr[j]+" "+arr[l]+" "+arr[r]);
                     l++;
                     r--;
                     while(l<r && arr[l]==arr[l-1])l++;
                     while(l<r && arr[r]==arr[r+1])r--;
                   }
                   else if(s>t)
                   {
                    r--;
                   }
                   else{
                    l++;
                   }
                }
            }
        }
    }
}
