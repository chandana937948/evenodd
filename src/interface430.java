interface parent3
{
    void parentsdemo(String COLOUR);
}
interface parent4 extends parent3
{
    void childsdemo(float height);
}
class child1 implements parent3,parent4 {
    public void parentsdemo(String COLOUR) {
        System.out.println("colour");
    }

    public void childsdemo(float height) {
        System.out.println(height);
    }
}
public class interface430 {
    public static void main(String[] args)
    {
        grandchild obj=new grandchild();
        obj.parentsdemo("white");
        obj.childsdemo(5.3f);
    }
}

