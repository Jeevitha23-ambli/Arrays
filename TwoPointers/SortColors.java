package TwoPointers;

import java.util.Arrays;

public class SortColors {
    //brute:sort the array
    //better:usinf count and overriding the original array
    public static void swap(int []arr,int l,int r)
    {
          int temp=arr[l];
          arr[l]=arr[r];
          arr[r]=temp;
    }
    public static void main(String[] args) {
        int arr[]={2,0,2,1,1,0};
        //{0,0,2,1,1,2}
        //
        int l=0,mid=0,r=arr.length-1;
        while(mid<=r)
        {
            if(arr[mid]==0)
            {
                swap(arr,l,mid);
                mid++;
                l++;

            }
            else if(arr[mid]==2)
            {
                swap(arr,r,mid);
                r--;
            }
            else{
                mid++;
            }
        }
        System.out.println(Arrays.toString(arr));

    }
}
