class A1{  //parent
    public void demo1()
    {
        System.out.println("grandparents");
    }
}
class B1 extends A1{ //child
    public void demo2()
    {
        System.out.println("both parent and child");
    }
}
class C1 extends B1
{
    public void demo3()
    {
        System.out.println("child");
    }
}
public class multi127 {
    public static void main(String[] args)
    {
        C1 sc=new C1();
        sc.demo1();
        sc.demo2();
        sc.demo3();
    }
}



