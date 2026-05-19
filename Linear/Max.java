public class Max {
    public static void main(String[] args)
    {
       int arr[]={1,2,7,8,3};
       int fmax=Integer.MIN_VALUE;
       int smax=Integer.MIN_VALUE;
        int tmax=Integer.MIN_VALUE;
       for(int ele:arr)
        {
            if(ele>fmax)
            {
                tmax=smax;
                smax=fmax;
                fmax=ele;
            }
            if(ele<fmax && ele>smax)
            {
                tmax=smax;
                smax=ele;
            }
            else
            {
                tmax=ele;
            }
        } 
        System.out.println(fmax);
        System.out.println(smax);
        System.out.println(tmax);
    }
}
