import java.util.*;
public class Maxdiff {
    public static void main(String[] args) {
        int arr[]={7, 1, 5, 3, 6, 4,9};
        int profit=0;
        int m=Integer.MAX_VALUE;
        //m=7 p=0 //m=1 p=0 //m=1 p=4 //m=1 p=2 //m=1 p=5 //m=1 p=3
        for(int i=0;i<arr.length;i++)
        {
             m=Math.min(m,arr[i]);
             profit=Math.max(profit, arr[i]-m);
        }
        System.out.println(profit);
    }
}
