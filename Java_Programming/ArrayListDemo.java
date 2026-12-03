import java.util.*;

class ArrayListDemo
{
    public static void main(String A[])
    {
        ArrayList<Integer> aobj = new ArrayList<Integer>();

        aobj.add(21);
        aobj.add(22);
        aobj.add(23);
        aobj.add(24);
        aobj.add(25);
        aobj.add(24);

        System.out.println(aobj);
        System.out.println(aobj.get(2));
        System.out.println(aobj.contains(24));
        System.out.println(aobj.size());

        aobj.set(2, 26);
        System.out.println(aobj);

        aobj.remove(2);
        System.out.println(aobj);

        System.out.println(aobj.isEmpty());

        aobj.clear();
        System.out.println(aobj);

    }
}