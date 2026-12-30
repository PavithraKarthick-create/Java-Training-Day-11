public class FruitsType1 
{
public static void main(String[] args) 
{
    int a[] = { 1, 2, 3,1, 2 };
    int b1 = 0;
    int b2 = 0;
    int total = 0;
    for(int i=0;i<a.length;i++)
    {
        if (a[i] == 1) {
            b1++;
        } 
        else if (a[i] == 2) 
        {
            b2++;
        }
        total = b1 + b2;
    }
    System.out.println(total);
}    
}
