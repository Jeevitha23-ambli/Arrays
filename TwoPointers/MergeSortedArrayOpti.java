package TwoPointers;

import java.util.Arrays;

public class MergeSortedArrayOpti {
    public static void main(String[] args) {
          int nums1[] = {1,2,3,0,0,0};
          int nums2[] = {2,5,6};
          int m=3;
          int n=nums2.length;
          int j=n-1;
          int i=m-1;
          int k=nums1.length-1;
          while(i>=0 && j>=0)
          {
            if(nums1[i]>=nums2[j])
            {
                nums1[k--]=nums1[i--];
            }
            else{
                nums1[k--]=nums2[j--];
            }
          }
          while(i>=0){
            nums1[k--]=nums1[i--];
          }
          while(j>=0)
          {
             nums1[k--]=nums2[j--];
          }
          System.out.println(Arrays.toString(nums1));
    }
}
