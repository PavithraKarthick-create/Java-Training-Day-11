public class LikeAWBSum
{
public static void main(String[] args) 
{
    int a[] = { 1, 0, 1, 0, 0, 1, 1, 1 };
    int k = 2;
    int l = 0;
    int zero = 0;
    int max = Integer.MIN_VALUE;
    for(int r=0;r<a.length;r++)
    {
        if (a[r] == 0) {
            zero++;
        }
        while (zero > k) 
        {
            if (a[l] == 0) {
                zero--;
            }
            l++;
        }
        max = Math.max(max, (r - l) + 1);
    }
    System.out.println(max);  
}    
}
