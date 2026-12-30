import java.util.HashSet;

public class Longestsubarray 
{
public static void main(String[] args)
{
    String s = "abcddcab";
    HashSet<Character> set = new HashSet<>();
    int l = 0;
    int max = Integer.MIN_VALUE;
    for(int r=0;r<s.length();r++)
    {
        char c = s.charAt(r);
        while (set.contains(c)) {
            set.remove(s.charAt(l));
            l++;
        }
        set.add(s.charAt(r));
        max = Math.max(max, (r - l) + 1);
    }
    System.out.println(max);
}
}

