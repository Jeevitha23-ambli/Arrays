package TwoPointers;

public class MinimumSubarraySum {
    public static void main(String[] args) {
        int[] arr={2,3,1,2,4,3};
        int t=7;
        //brute
        int s=0;
        int l=Integer.MAX_VALUE;
        for(int i=0;i<arr.length-1;i++)
        {
            s=0;
           for(int j=i+1;j<arr.length;j++)
           {
            s +=arr[i]+arr[j];
            if(s==t)
            {
              l=Math.min(l,j-i+1);
            }
           }
          
        }
        System.out.println(l);
    }
}
