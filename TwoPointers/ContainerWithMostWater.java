package TwoPointers;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int max=Integer.MIN_VALUE;
        int arr[]={5,4,3,2,1};
        //        [0,1,2,3,4]
        // i=0;4 6 6 4
        // i=1// 3 4 3
        // i=2// 2 2 
        //i=3// 2
        for(int i=0;i<arr.length-1;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                int a=Math.min(arr[i],arr[j])*(j-i);
                max=Math.max(a,max);
            }

        }
        System.out.println(max);
    }
}
