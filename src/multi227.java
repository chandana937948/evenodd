class veh{
    String fueltype;
    String  wheels;
    veh(String fueltype,String wheels){
        this.fueltype=fueltype;
        this.wheels=wheels;
    }
    public void veh1(){
        System.out.println(fueltype+" "+wheels);
    }
}
class bike extends veh{
    String color;
    String reg;
    bike(String fueltype,String wheels,String color,String reg){
        super(fueltype,wheels);
        this.color=color;
        this.reg=reg;
    }
    public void bike1(){
        System.out.println(color+" "+reg);
    }
}
class rider extends bike{
    double price;
    rider(String fueltype,String wheels,String color,String reg,double price){
        super(color,wheels,fueltype,reg);
        this.price=price;
    }
    public void ride1()
    {
        System.out.println(price);
    }
}

public class multi227 {
    public static void main(String[] args)
    {
        rider sc=new rider("goal","round","black","rg",1000);
        sc.veh1();
        sc.bike1();
        sc.ride1();
    }
}


