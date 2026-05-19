package TwoPointers;
import java.util.*;

public class ThreeSumHashset {
    public static void main(String[] args) {
          int arr[]={-1,0,1,2,-1,-4};
       List<List<Integer>>  li= new ArrayList<>();
        Arrays.sort(arr);
        //arr[i]+arr[j]+arr[k]=0
        //in seark of kth ele
        //t=-arr[i]
       // nedd=t-arr[j]
        HashSet<Integer> h= new HashSet<>();
        for(int i=0;i<arr.length-2;i++)
        {
            if(i>0 && arr[i]==arr[i-1]) continue;
            int t=-arr[i];
             for(int j=i+1;j<arr.length;j++)
             {
                int need=t-arr[j];
                if(h.contains(need))
                {
                     li.add(Arrays.asList(arr[i], arr[j], need));
                }
                h.add(arr[j]);


             }
        }
        System.out.println(li);

    }
}
