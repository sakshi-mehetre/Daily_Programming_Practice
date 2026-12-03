import java.util.*;

class TreeSetDemo
{
    public static void main(String A[])
    {
        TreeSet <Integer> hobj = new TreeSet<Integer>();

        hobj.add(71);
        hobj.add(21);
        hobj.add(11);
        hobj.add(101);
        hobj.add(51);

        System.out.println(hobj); 

        System.out.println(hobj.remove(101));     // return true or false
        System.out.println(hobj);

        System.out.println(hobj.contains(101));     //return true or false 
        System.out.println(hobj.size());

        System.out.println(hobj.isEmpty());

        hobj.clear();


    }
}