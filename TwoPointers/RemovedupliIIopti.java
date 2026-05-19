package TwoPointers;

import java.util.Arrays;

public class RemoveDupliIIOpti {
    public static void main(String[] args) {
        int arr[]={0,0,0,1,2,2,2,2,2,2,3,3};
        if(arr.length==0) return;
        if(arr.length==2) 
        {
            System.out.println(Arrays.toString(arr));
            return;
        }
        int k=2;
        for(int i=2;i<arr.length;i++)
        {
            if(arr[i]!=arr[k-2])
            {
                arr[k++]=arr[i];
            }
        }
        System.out.println(Arrays.toString(Arrays.copyOf(arr, k)));
    }
}

//0,0,0,1,2,2,2,2,2,2,3,3
//0,0,1,2,2,3,3