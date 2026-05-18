class aa
{
    void demo()
    {
        class bb
        {
            void demos()
            {
                System.out.println("inner local class");
            }
        }
        bb obj1=new bb();
        obj1.demos();
    }
}
public class localclassm11 {
    public static void main(String[] args)
    {
        aa obj=new aa();
        obj.demo();
    }
}
