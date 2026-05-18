class outer
{
    class inner
    {
        void demo()
        {
            System.out.println("inner class");
        }
    }
    void fullstack()
    {
        inner i=new inner();
        i.demo();
    }
}
public class innerclassm21 {
    public static void main(String[] args)
    {
        outer o=new outer();
        o.fullstack();

    }
}
