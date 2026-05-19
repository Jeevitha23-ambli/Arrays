package TwoPointers;

import java.util.HashSet;

public class Threesum {
    public static void main(String[] args) {
        int arr[]={1,2,5,6,8,9};
        int t=11;
        for(int i=0;i<arr.length;i++)
        {
            HashSet<Integer> h= new HashSet<>();
            for(int j=i+1;j<arr.length;j++)
            {
                int need = t-arr[i]-arr[j];
            
            if(h.contains(need))
            {
                System.out.println(arr[i]+" "+arr[j]+" "+need);
                return;
            }
            else{
                h.add(arr[j]);
            }
        }
    }
    System.out.println("not found");
}
}

// int arr[]={1,2,5,6,8,9};
//  int t=11;
//  i=0  need=11-1-2=9 h.add(2);
//  i=1 need=11-2-5    h.add(5)
//  i=3 need=11-5-6    h.add(6)
//  i=4 