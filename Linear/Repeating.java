import java.util.*;
public class Repeating {
    public static void main(String[] args) {
        int []arr={1,2,3,4,3};
        // int c=0;
        // for(int i=0;i<arr.length;i++)
        // {
        //     c=0;
        //     for(int j=i+1;j<arr.length;j++)
        //     {
        //         if(arr[i]==arr[j])
        //             {
        //                 c++;
        //             }
                
        //     }
        //     if(c>=1)
        //     {
        //         System.out.println(arr[i]);
        //         return;
        //     }
        // }
        HashMap<Integer,Integer> h= new HashMap<>();
        for(int ele:arr)
        {
          h.put(ele,h.getOrDefault(ele,0)+1);
        }
        for(int i=0;i<arr.length;i++)
        {
          if(h.get(arr[i])>1)
          {
            System.out.println(arr[i]);
            return;
          }
        }
    }
}
