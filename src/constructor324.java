class dog
{
    String name;
    String colour;
    String bread;
    int age;
    dog(String name,String colour,String bread,int age)
    {
        this.name = name;
        this.colour = colour;
        this.bread = bread;
        this.age = age;
    }
    public void java()
    {
        System.out.println((name+" "+colour+" "+bread+" "+age));
    }
}
public class constructor324 {
    public static void main(String[] args)
    {
        dog obj=new dog("lucky","white","bow",18);
        obj.java();
    }
}
