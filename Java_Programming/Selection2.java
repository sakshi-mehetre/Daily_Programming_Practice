import java.util.*;

class Selection2
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int no = 0;

        System.out.println("Enter your Age:");
        no = sobj.nextInt();

        if((no <= 18))
        {
            System.out.println("Not Allowed");
        }
        else
        {
            System.out.println("Allowed");
        }
    }
}