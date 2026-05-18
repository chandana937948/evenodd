class dog1
{
    String name;
    String colour;
    dog1(String name,String colour)
    {
        this.name=name;
        this.colour=colour;
    }
    public void dogdetails()
    {
        System.out.println(name+" "+colour);
    }

}
class babydog extends dog1
{

    String breed;
    int age;
    babydog(String name,String colour,String breed,int age){
        super(name,colour);
        this.breed=breed;
        this.age=age;

    }
    public void babydogdeatils(){
        System.out.println(breed+" "+age);
    }

}

public class inhert224 {
    public static void main(String[] args) {
        babydog obj=new babydog("chintu","white","lab",2);
        obj.dogdetails();
        obj.babydogdeatils();


    }
}

