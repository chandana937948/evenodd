class icic
{
    public double intrest()
    {
        return 8.5;
    }
}
class vehicleloan extends icic{
    public double intrest()
    {

            return 9.5;
        
    }


}
class personalloan extends icic{
    public double intrest()
    {
        return 7.5;
    }
}
public class overload328 {
    public static void main(String[] args)
    {
        vehicleloan obj=new vehicleloan();
        personalloan obj1=new personalloan();
       System.out.println( obj.intrest());
       System.out.println(obj1.intrest());

    }
}
