import java.util.*;

class TreemapDemo
{
    public static void main(String A[])
    {
        TreeMap <Integer, String> hobj = new TreeMap<Integer, String>();

        hobj.put(11,"Sakshi");
        hobj.put(12, "Seeta");
        hobj.put(13,"Ram");
        hobj.put(14,"Raj");
        hobj.put(15,"Rani");
        hobj.put(12,"Manish");

        System.out.println(hobj);
        System.out.println(hobj.size());

        System.out.println(hobj.keySet());
        System.out.println(hobj.values());

        System.out.println(hobj.entrySet());

        System.out.println(hobj.get(12));

        System.out.println(hobj.containsKey(14));
        System.out.println(hobj.containsValue("Raj"));


    }
}