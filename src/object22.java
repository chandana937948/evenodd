class name
{
    String name="chandu";
    String branch="ECE";
    int rollnumber=22;
    long phone=123456789;
}
class job
{
    String name="chandu";
    String role="developer";
    double salary=20000;

}
public class object22 {
    public static   void main(String[] args){
    name sc= new name();
    job sc1=new job();
    System.out.println(sc.name+" "+sc.branch+" "+ sc.rollnumber+" "+sc.phone);
    System.out.println(sc1.name+" "+sc1.role+" "+sc1.salary);
}

}
