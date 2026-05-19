package TwoPointers;

public class Closestpair {
    public static void main(String[] args) {
        int arr[]={2,5,6,7,8};
        int t=9;
        int l=0;
        int r=arr.length-1;
        int best=Integer.MAX_VALUE;
        int ansl=-1, ansr=-1;
        while(l<r)
        {
            int sum=arr[l]+arr[r];
            int diff=Math.abs(sum-t);

            if(diff<best)
            {
                best=diff;
                ansl=l;
                ansr=r;
            }

            if(sum<t)
            { 
               
                l++;

            }
            else{
                r--;
            }


        }
        System.out.println(arr[ansl]+" "+arr[ansr]);
    }
}
