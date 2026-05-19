public class First{
    public static void main(String[] args)
    {
        int[] arr={1,2,3,3,4,5,5,6,7,7,8,0,0};
        boolean visited[]=new boolean[arr.length];
        int c=0;
       
        for(int i=0;i<arr.length;i++)
        {
            c=1;
            if(visited[i])continue;
            for(int j=i+1;j<arr.length;j++)
            {
                
                if(arr[i]==arr[j]){
                    c++;
                    visited[j]=true;
                }
               
            }
           
                System.out.print(arr[i]+":"+c+" ");
            
        }

    }

}