package TwoPointers;
public class FourSum {
    public static void main(String[] args) {
       int[] arr={1,0,-1,0,-2,2};
       int t=0;
       int s=0;
       for(int i=0;i<=arr.length-4;i++)
        {
            for(int j=i+1;j<=arr.length-3;j++)
            {
                for(int k=j+1;k<=arr.length-2;k++)
                {
                    for(int l=k+1;l<arr.length;l++)
                    {
                      s=arr[i]+arr[j]+arr[k]+arr[l];
                      if(s==t)
                      {
                         System.out.println(arr[i]+" "+arr[j]+" "+arr[k]+" "+arr[l]);
                        
                      }
                    }
                }
            }
        } 
    }
}
