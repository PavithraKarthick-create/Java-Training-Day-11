import java.util.HashMap;

public class UsingHashmap 
{
    public static void main(String[] args) 
{
    String s = "abababa";
    HashMap<Character, Integer> map = new HashMap<>();
    int l = 0;
    for(int r=0;r<s.length();r++)
    {
        char c = s.charAt(r);
        map.put(c, map.getOrDefault(c, 0) + 1);

    }
    System.out.println(map);
    if(map.size()==3)
    {
        System.out.println(map.size());
    }
    else
    {
        map.remove(s.charAt(l));
        l++;
    }
}    
}
