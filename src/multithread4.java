class employe extends Thread {
    String id;
    String name;
    String roll;
    String cname;
    String department;

    employe(String id, String name, String roll, String cname, String department) {
        this.id = id;
        this.name = name;
        this.roll = roll;
        this.cname = cname;
        this.department = department;
    }

    public void run() {
        System.out.println("enter the id from employe");
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("enter the name from employe");
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("enter the roll from employe");
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println(cname + " " + department);
        }
    }
}
class company extends Thread {
    String ccname;
    String branch;
    String address;

    company(String ccname, String branch, String address) {
        this.ccname = ccname;
        this.branch = branch;
        this.address = address;

    }

    public void run() {
        System.out.println("enter the ccname");
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("enter the branch");
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
            System.out.println("address");


        }
    }
}
public class multithread4 {
    public static void main(String[] args)
    {
        employe a1=new employe("cl520","ram","developer","infosys","testing");
       a1.start();
       company c1=new company("infosys","bangl","banglore");
       c1.start();
        employe a2=new employe("cl320","seenu","taster","wipro","testing");
        a2.start();
        company c2=new company("wipro","hyb","hyderabad");
        c2.start();
        employe a3=new employe("cl546","chandu","sales","ibm","sales");
        a3.start();
        company c3=new company("ibm","chennai","chennai");
        c3.start();




    }

}
