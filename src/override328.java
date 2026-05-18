class ab
{
    String name;
    String colour;
    String ram;
    String rom;
    public void mobile(String name,String colour, String ram,String rom)
    {

        System.out.println(name+" "+colour+" "+ram+" "+rom);
    }
}
class cd extends ab {
    String name;
    String colour;
    String ram;
    String rom;

    public void mobile(String name, String colour, String ram, String rom) {
        System.out.println(name + " " + colour + " " + ram + " " + rom);
    }
}
public class override328 {
    public static void main(String[] args)
    {
        cd obj=new cd();
        obj.mobile("redmi","white","62 gb","16 gb");

    }
}
