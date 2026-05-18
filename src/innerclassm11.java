class outers
{
    class inner
    {
        void demo()
        {
            System.out.println("inner class");
        }
    }
}
public class innerclassm11 {
    public static void main(String[] args)
    {
        outers o=new outers();
        outers. inner i =o.new inner();
        i.demo();

    }
}
