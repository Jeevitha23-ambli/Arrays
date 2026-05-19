package TwoPointers;
import java.util.*;
public class Threesumopti {
    public static void main(String[] args) {
       int arr[]={1,5,6,8,9};
        int t=11;
        int l=0,r=0;
        Arrays.sort(arr);
        for(int i=0;i<arr.length-2;i++)
        {
            if(i>0 && arr[i]==arr[i-1])continue;
             l = i+1;
             r = arr.length-1;
           while(l<r){
           int sum=arr[i]+arr[l]+arr[r];  
           if(sum==t)
           {
            System.out.println(arr[i]+" "+arr[l]+" "+arr[r]);
            return;
           }
           else if(sum>t)
           {
             r--;
           }
           else{
             l++;
           }
        }
        }
        System.out.println("Not found");
    }
}
