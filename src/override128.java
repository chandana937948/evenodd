class parent
{
    public void demoss()
    {
        System.out.println("parent mobile");
    }
}
class child extends parent{
    public void demoss()
    {
        System.out.println("child mobile");
    }
}
public class override128 {
    public static void main(String[] args)
    {
        child obj=new child();
        obj.demoss();
    }


}
