public class SlidingWindowwithVaraibleSize 
{
    static public int varaiblesize(int a[],int tagret)
    {
        int l = 0;
        int sum = 0;
        int minlength = Integer.MAX_VALUE;
        for(int r=0;r<a.length;r++)
        {
            sum += a[r];
            while(sum>=tagret)
            {
                int length = r - l + 1;
                minlength = Math.min(minlength, length);
                sum-=a[l];
                l++;
            }
        }
        return minlength;
    }
    public static void main(String[] args) {
        int a[] = { 1, 2, 3, 4,5,6};
        int target = 7;
        System.out.println(varaiblesize(a, target));
    }
}