class games
{
   private String pname="chandana";
   private int health=99;
    private int level=11;
    public String getpname()
    {
        return pname;
    }
    public int gethealth()
    {
        return health;
    }
    public int getlevel()
    {
        return level;
    }
    public void setpname(String s)
    {
        this.pname=s;
    }
    public void sethealth( int t)
    {
        this.health=t;
    }
    public void setlevel(int u)
    {
        this.level=u;
    }
}
public class encap229 {
    public static void main(String[] args)
    {
        games obj = new games();
        System.out.println(obj.getpname());
        System.out.println(obj.gethealth());
        System.out.println(obj.getlevel());

        obj.setpname("vandana");
        obj.sethealth(100);
        obj.setlevel(12);
        System.out.println(obj.getpname());
        System.out.println(obj.gethealth());
        System.out.println(obj.getlevel());


    }
}

