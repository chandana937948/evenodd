 interface a2
{
   default void person(String name, int age)
    {
        System.out.println(name+" "+age);
    }
   static void dog(String colour)
    {
        System.out.println(colour);
    }
}
class b2 implements a2
{

}
public class interface230 {
    public static void main(String[] args){
        b2 obj=new b2();
        obj.person("seenu",21);
        a2.dog("black");
    }
}
