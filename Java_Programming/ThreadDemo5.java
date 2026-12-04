class demo extends Thread
{
    public void run()
    {
        System.out.println("Thread is running...");
    }
}


class ThreadDemo5
{
    public static void main(String[] A)
    {
        System.out.println("Inside Main Thread");

        demo dobj1 = new demo();
        demo dobj2 = new demo();

        dobj1.start();
        dobj2.start();

        System.out.println("End on main thread");
    }
}