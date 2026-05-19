package TwoPointers;
import java.util.*;
//brute use of i,j,k loop
//better is use of hash set
public class ThreesumZero {
    public static void main(String[] args) {
        int arr[]={-1,0,1,2,-1,-4};
       List<List<Integer>>  li= new ArrayList<>();
        Arrays.sort(arr);
        for(int i=0;i<arr.length-2;i++)
        {
           if(i>0 && arr[i]==arr[i-1]) continue;
            int l=i+1;
            int r=arr.length-1;
            while(l<r)
            {
                int sum=arr[i]+arr[l]+arr[r];
                if(sum==0)
                {
                   
                li.add(Arrays.asList(arr[i], arr[l], arr[r]));
                 l++;
                 r--;
                 while(l<r && arr[r]==arr[r+1])r--;
                while(l<r && arr[l]==arr[l-1])l++;
                }
                else if(sum>0)
                {
                    r--;
                    
                }
                else{
                   l++;
                    
                }
                
            }
          
        }
          System.out.println(li);
    }
}
