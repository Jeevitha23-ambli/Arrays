import java.util.ArrayList;
import java.util.Collections;

public class Sec {
    public static void main(String[] args) {
        int []arr={25,89,9,3,20,23};
        // boolean flag=true;
        // ArrayList<Integer> res= new ArrayList<>();
        // for(int i=0;i<arr.length-1;i++)
        // {
        //     flag=true;
        //     for(int j=i+1;j<arr.length;j++)
        //     {
        //        if(arr[j]>arr[i])
                   //{
        //         flag=false;
        //         break;
        //        } 
        //     }

        //     if(flag==true)
        //        {
        //         res.add(arr[i]);
        //        }
        // }
        // res.add(arr[arr.length-1]);
        // System.out.println(res);


        ArrayList<Integer> res= new ArrayList<>();
        res.add(arr[arr.length-1]);
        int max=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--)
        {
            if(arr[i]>max)
            {
               res.add(arr[i]);
               max=arr[i];
            }
        }
        Collections.reverse(res);
        System.out.println(res);

    }
}
