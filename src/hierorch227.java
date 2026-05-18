class banks{
    String ifsc;
    banks(String ifsc){
        this.ifsc=ifsc;
    }
    public void bdetails(){
        System.out.println(ifsc);
    }
}
class person1 extends banks{
    String name;
    String address;
    person1( String ifsc,String name,String address){
        super(ifsc);
        this.name=name;
        this.address=address;
    }
    public void p1details(){
        System.out.println(name+" "+address+" "+ifsc);
    }
}
class person2 extends banks{
    String name;
    double account;
    person2(String ifsc,String name,double account){
        super(ifsc);
        this.name=name;
        this.account=account;
    }
    public void p2details(){
        System.out.println(ifsc+" "+name+" "+" "+account);
    }
}

public class hierorch227 {
    public static void main(String[] args)
    {
        person1 sc=new person1("KA5406","Ruchi","chelur");
        sc.bdetails();
        sc.p1details();
        person2 sc1=new person2("KA5401","Rashi",540612);
        sc.bdetails();
        sc1.p2details();



    }
}
