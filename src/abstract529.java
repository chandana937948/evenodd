abstract class vehicless
{
    String name;
    String colour;
    vehicless(String name,String colour)
    {
        this.name=name;
        this.colour = colour;
    }
    abstract void display();

}
class carsss extends vehicless {

    String speed;
    carsss(String name, String colour, String speed) {
        super(name,colour);
       this.speed=speed;

    }

    public void display() {
        System.out.println(name+ " " +colour+" "+speed);
    }
}

class motorcycle extends vehicless
{
    int cost;
    motorcycle(String name,String colour,int cost)
    {
        super(name,colour);
        this.cost=cost;
    }
    public void display()
    {
        System.out.println(name+" "+colour+" "+cost);
    }
}
public class abstract529 {
    public static void main(String[] args)
    {
        carsss obj=new carsss("toyato","block","80km");
        obj.display();
        motorcycle obj1=new motorcycle("ktm","white",10000);
        obj1.display();
    }
}
