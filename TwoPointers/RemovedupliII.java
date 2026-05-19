package TwoPointers;

import java.util.ArrayList;
import java.util.List;

//brute:keep exactly two occurneces  counting approch if c<=2 add to list if arr[i]==arr[i-1] c++ else c=1
public class RemovedupliII {
    public static void main(String[] args) {
        
        List<Integer> l= new ArrayList<>(); 
        int arr[]={0,0,1,1,1,1,2,2,2,3,3,4,4};
        if(arr.length==0) return;
        l.add(arr[0]);
        if(arr.length>1)
        {
        l.add(arr[1]);
        }
        for(int i=2;i<arr.length;i++)
        {
            if(arr[i]!=l.get(l.size()-2))
            {
                l.add(arr[i]);
            }
        }
        System.out.println(l);
    }
}
