abstract class dels
{
    abstract void messages(String m);
    void success()
    {
        System.out.println("data upload successfully");
    }
}
class rams extends dels{
    void messages( String m)
    {
        System.out.println("message sent");
    }
    void success()
    {
        System.out.println("hai");
    }
}
public class abstract229 {
    public static void main(String[] args)
    {
        rams obj=new rams();
        obj.messages(" ");
        obj.success();
    }
}


