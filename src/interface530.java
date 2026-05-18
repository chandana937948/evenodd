interface c1
{
    void c1details( String companyname,String address);

}
interface c2 extends c1
{
    void c2details(String companyname,String address,String ename,double salary,String role);

}
interface c3 extends c1
{
   void c3details(String companyname,String address,String department,String project);
}
class c4 implements c1,c2,c3{

    public void c1details(String companyname,String address){
        System.out.println(companyname+" "+address);
    }
    public void c2details(String companyname,String address,String ename,double salary,String role)
    {
        System.out.println(companyname+" "+address+" "+ename+" "+salary+" "+role);
    }
   public void c3details(String companyname,String address,String department,String project)
    {
        System.out.println(companyname+" "+address+" "+department+" "+project);
    }






}
public class interface530 {
    public static void main(String[] args)
    {
       c4 sc=new c4();
       sc.c1details("hcl","manyata");
       sc.c2details("wipro","bangl","chandu",1000,"developer");
       sc.c3details("wipro","bangl","IT","JAVA");

    }
}
