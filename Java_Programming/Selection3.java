import java.util.*;

class Selection3
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int std = 0;

        System.out.println("Enter your standard:");
        std = sobj.nextInt();

        if(std == 1)
        {
            System.out.println("9.30 AM");
        }
        else if(std == 2)
        {
            System.out.println("10.30AM");
        }
        else if(std == 3)
        {
            System.out.println("11.30 AM");
        }
        else 
        {
            System.out.println("Invalid");
        }

    }
}