interface fruits
{
    default void apple()
    {
        System.out.println(" sweet aples");
    }
     default void mango()
     {
         System.out.println(" sweet mangos");
     }
}
class fruitss implements fruits
{

}
public class interface630 {
    public static void main(String[] args)
    {
        fruits obj=new fruitss();
        obj.apple();
        obj.mango();

    }
}
