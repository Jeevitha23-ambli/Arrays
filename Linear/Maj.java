public class Maj {
    public static void main(String[] args) {
        int arr[]={1,3,3,3,2,3};
        int n=arr.length;
        int c=1;
        int ele=arr[0];
        for(int e:arr)
        {
            if(c==0)
            {
                ele=e;
               c=1;
            }
            else if(ele==e)
            {
                c++;
            }
            else{
                c--;
            }
        }
         c=0;
        for(int i=0;i<n;i++)
        {
            if(arr[i]==ele)c++;
        }
        if(c>n/2) System.out.println(ele);
        else System.out.println("No majority ele");
    }
}

// public class Maj{
//     public static void main(String[] args) {
//         int arr[]={1,2,3,3,4,2,3,1};
//         int c=0;
//         int max=0;
//         int ele=0;
//         boolean v[]=new boolean[arr.length];
//         for(int i=0;i<arr.length;i++)
//         {
//             if(v[i]) continue;
//             c=1;
//             for(int j=0;j<arr.length;j++)
//             {
//                 if(arr[i]==arr[j])
//                 {
//                     v[j]=true;
//                     c++;
//                 }
//             }
//             if(c>max)
//             {
//                 max=c;
//                 ele=arr[i];
//             }
//         }
//         System.out.println(ele);
//     }
// }