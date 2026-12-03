import java.util.*;

class StackDemo
{
    public static void main(String A[])
    {
        Stack <String> sobj = new Stack<String>();

        sobj.push("Pune");
        sobj.push("Mumbai");
        sobj.push("Satara");
        sobj.push("Nashik");
        sobj.push("Beed");

        System.out.println(sobj);

        System.out.println(sobj.pop());
        System.out.println(sobj);

        System .out.println(sobj.peek());

        System.out.println(sobj.empty());
        System.out.println(sobj.search("Satara"));  

    }
}