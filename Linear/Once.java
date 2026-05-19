public class Once {
    public static void main(String[] args) {
        int arr[]={1,2,1,3,3};
        int ans=0;
        for(int i=0;i<arr.length;i++)
        {
            ans ^=arr[i];
        }
        System.out.println(ans);

    }
}
