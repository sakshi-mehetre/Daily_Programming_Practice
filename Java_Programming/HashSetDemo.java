import java.util.*;

class HashSetDemo
{
    public static void main(String A[])
    {
        HashSet <Integer> hobj = new HashSet<Integer>();

        hobj.add(11);
        hobj.add(21);
        hobj.add(51);
        hobj.add(101);
        hobj.add(51);
        hobj.add(101);

        System.out.println(hobj); 

        System.out.println(hobj.remove(101));
        System.out.println(hobj);

        System.out.println(hobj.contains(101));
        System.out.println(hobj.size());

        System.out.println(hobj.isEmpty());

        hobj.clear();


    }
}