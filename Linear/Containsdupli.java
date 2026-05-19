import java.util.HashSet;

public class Containsdupli {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        // boolean v[]=new boolean[arr.length];
        // boolean contains=false;
        // for(int i=0;i<arr.length;i++)
        // {
           
        //     for(int j=i+1;j<arr.length;j++)
        //     {
        //         if(arr[i]==arr[j])
        //         {
        //             v[j]=true;
        //             contains=true;
        //         }
        //     }
        //     if(contains)
        //     {
        //         System.out.println("Has duplicates");
        //         break;
        //     }

        // }
        // System.out.println("No duplicates");
        HashSet<Integer> h= new HashSet<>();
        for(int ele:arr)
        {
           if(h.contains(ele))
           {
            System.out.println("has duplicates");
            return;
           }
           h.add(ele);

        }
        System.out.println("no duplicates");
    }
}
