class abcde
{
    String name;
    int age;
    abcde(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
    public void java()
    {
        System.out.println(name+" "+age);
    }

}
public class constructer124 {
    public static void main(String[] args)
    {
        abcde obj=new abcde( "ajay",18);
        obj.java();
    }
}
