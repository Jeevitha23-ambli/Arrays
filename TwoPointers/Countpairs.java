package TwoPointers;

public class Countpairs {
   
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int k=7;
        int c=0;
        int l=0;
        int r=arr.length-1;
       
        while(l < r) {
              int sum = arr[l] + arr[r];
              if(sum == k) {
                 c++;
                 l++;
                 r--;
                  
                } 
               else if(sum>k)
                {
                    r--;
                    
                }
            else{
                  l++;
        }
    }
        System.out.println(c);
        
}
}



