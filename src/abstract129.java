abstract class del
{
    abstract void java();
    abstract void display();

}
class chandu extends del{
    public void java()
    {
      System.out.println("hello java");
    }
    public void display()
    {
        System.out.println("hello react");

    }

}
public class abstract129 {
    public static void main(String[] args)
    {
        chandu obj=new chandu();
        obj.java();
        obj.display();
    }
}
