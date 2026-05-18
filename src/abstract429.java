abstract class vehicle
{
    abstract void car();
    abstract void motorcycle();
}
class vehicles extends vehicle
{
    public void car()
    {
        System.out.println("toyato");
    }
    public void motorcycle()
    {
        System.out.println("ktm");
    }
}
public class abstract429 {
    public static void main(String[] args) {
        vehicles obj=new vehicles();
        obj.car();
        obj.motorcycle();

    }
}
