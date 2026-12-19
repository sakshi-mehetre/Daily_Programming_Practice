interface Demo
{
    int no = 11;                // public static final
    void fun();                 //public and abstract
}

class Hello implements Demo
{
    // Error                             // error coz Hello does not implement fun() method.... means it does not give body to fun()
}

class InterfaceDemoX
{
    public static void main(String A[])
    {

    }
}