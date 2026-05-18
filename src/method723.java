class mobile
{
    int battery=12;
    public void mobile_details(String name,String colour,String ram,String rom)
   {
    System.out.println(name+" "+colour+" "+ram+" "+rom);
   }
public void message()
{
    if(battery<=20)
    {
        System.out.println("low battery for charge");
    }
}
}

public class method723 {
    public static void main(String[] args) {
        mobile obj = new mobile();
        obj.mobile_details("redmi", "white", "1000gb", "2000gb");
        obj.message();
    }
}

