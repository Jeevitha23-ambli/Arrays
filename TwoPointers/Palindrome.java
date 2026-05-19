package TwoPointers;

public class Palindrome {
    public static void main(String[] args) {
        int []arr={5, 6, 7, 6, 8};
        int l=0;
        int r=arr.length-1;
        while(l<r)
        {
            if(arr[l]!=arr[r])
            {
                System.out.println("Not a palindrome");
                return;
            }      
            l++;
            r--;          
        }
        System.out.println("Is a palindrome");
    }
}
