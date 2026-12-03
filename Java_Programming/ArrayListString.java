import java.util.*;

class ArrayListString
{
    public static void main(String A[])
    {
        ArrayList<String> aobj = new ArrayList<String>();

        aobj.add("Pune");
        aobj.add("Mumbai");
        aobj.add("Satara");
        aobj.add("Rahuri");
        aobj.add("Beed");
        aobj.add("Pune");

        System.out.println(aobj);
        System.out.println(aobj.get(2));
        System.out.println(aobj.contains("Rahuri"));
        System.out.println(aobj.size());

        aobj.set(2, "Katraj");
        System.out.println(aobj);

        aobj.remove(2);
        System.out.println(aobj);

        System.out.println(aobj.isEmpty());

        aobj.clear();
        System.out.println(aobj);

    }
}