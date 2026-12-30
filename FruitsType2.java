import java.util.HashMap;

public class FruitsType2 
{
    public static void main(String[] args) 
{
    int a[] = { 1, 2, 1, 3 };
    HashMap<Integer, Integer> map = new HashMap<>();
    int l = 0;
    int max = 0;
    for(int r=0;r<a.length;r++)
    {
        int newElement = a[r];
        map.put(newElement, map.getOrDefault(newElement, 0) + 1);
        while(map.size()>2)
        {
            int oldElement = a[l];
            map.put(oldElement, map.get(oldElement) - 1);
            if (map.get(oldElement) == 0) 
            {
                map.remove(oldElement);
            }
            l++;
            max = Math.max(max, r - l + 1);
        }
    }
    System.out.println(max);

}    
}
