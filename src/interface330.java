interface parents
{
    void parentsdemo(String COLOUR);
}
interface childs extends parents
{
    void childsdemo(float height);
}
class grandchild implements childs
{
    public void parentsdemo(String COLOUR)
    {
        System.out.println("colour");
    }
    public void childsdemo(float height)
    {
        System.out.println(height);
    }
}
public class interface330 {
    public static void main(String[] args)
    {
        grandchild obj=new grandchild();
        obj.parentsdemo("white");
        obj.childsdemo(5.3f);
    }
}
