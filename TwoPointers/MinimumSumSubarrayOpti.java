package TwoPointers;

public class MinimumSumSubarrayOpti {
    public static void main(String[] args) {
        int arr[]={2,3,1,2,4,3};
        int t=7;
        int l=0;
        
        int r=0;
        int sum=0;
        int len=Integer.MAX_VALUE;
        while(r<arr.length)
        {
            sum +=arr[r];
           while(sum>=t)
            {
                len=Math.min(l,r-l+1);
                sum -=arr[l];
                l++;

            }
            r++;

        }
        System.out.println(len);
    }
}
