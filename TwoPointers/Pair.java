package TwoPointers;

public class Pair {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int target=7;
        int l=0;
        int r=arr.length-1;
        while(l<r)
        {
            if(arr[l]+arr[r]==target)
            {
                System.out.println("true");
                return;
            } 
            if(arr[l]+arr[r]>target)
            {
                r--;
            }else{
                l++;
            }
        }
        System.out.println("Not found:false");
}
}

