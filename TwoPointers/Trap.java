package TwoPointers;

public class Trap {
    public static void main(String[] args) {
        int arr[]={0,1,0,2,1,0,1,3};
        int sum=0;
        
        for(int i=0;i<arr.length-1;i++)
        {
            int rightmax=0;
             int leftmax=0;
            
            for(int j=0;j<i;j++)
            {
                leftmax=Math.max(leftmax,arr[j]);
            }
        
          
            for(int j=i;j<arr.length;j++)
            {
                rightmax=Math.max(rightmax,arr[j]);
            }
        
        int h=Math.min(leftmax,rightmax)-arr[i];
        sum+=h;
        }
        System.out.println(sum);
    }
}
