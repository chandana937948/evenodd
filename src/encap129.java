class ab1
{
    private String pname="apple";
    private int pricess=200;
    public String getpname()
    {
        return pname;
    }
    public int getpricess()
    {
        return pricess;
    }
    public void setpname(String S)
    {
      this.pname=S;
    }

    public void setpricess(int g)
    {
      this.pricess=g;
    }
}

public class encap129 {
    public static void main(String[] args) {
        ab1 obj=new ab1();
         System.out.println(obj.getpname());
       System.out.println( obj.getpricess());
       obj.setpname("kashmir apple");
       obj.setpricess(250);
        System.out.println(obj.getpname());
        System.out.println( obj.getpricess());

    }
}
