public class min {
   public static void main(String[] args) {
    int arr[]={1,6,7,8,0};
    int fmin=Integer.MAX_VALUE;
    int smin=Integer.MAX_VALUE;
    for(int ele:arr)
    {
        if(ele<fmin)
        {
            smin=fmin;
            fmin=ele;
        }
        else{
            if(ele>fmin && ele<smin)
            {
                smin=ele;
            }
        }
    }
    System.out.println(fmin);
    System.out.println(smin);
   } 
}
