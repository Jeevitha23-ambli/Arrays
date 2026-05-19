package TwoPointers;

import java.util.Arrays;

public class MergeSortedArraybrute {
    public static void main(String[] args) {
       int nums1[] = {1,2,3,0,0,0};
       int m = 3;
       int nums2[] = {2,5,6};
       int i=0;
       int j=0;
       int k=0;
       int n=nums2.length;
       int []res= new int[nums1.length];
       while(i<m && j<n)
       {
        if(nums1[i]<=nums2[j])
        {
            res[k++]=nums1[i++];
        }
        else{
            res[k++]=nums2[j++];
        }
       }
       while(i<m){
          res[k++]=nums1[i++];
       }
       while(j<n){
          res[k++]=nums2[j++];
       }
       System.out.println(Arrays.toString(res));
    }
}
