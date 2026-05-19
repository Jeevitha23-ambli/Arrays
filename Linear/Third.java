public class Third {
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int ans1=0,ans=0;
        //int n=arr.length+1; coz one number is missing so
        for(int i=1;i<=arr.length+1;i++)
        {
            ans1 ^= i;
        }
        for(int i=0;i<arr.length;i++)
        {
            ans ^=arr[i];
        }
        System.out.println(ans1);
        System.out.println(ans);
        System.out.println(ans1^ans);
    }
}
