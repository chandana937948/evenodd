class a{
    public void a1(){
        System.out.println("parent");
    }
}
class b extends a{
    public void b1(){
        System.out.println("child1");
    }
}
class c extends a{
    public void c1(){
        System.out.println("child2");
    }
}
public class herachical127 {
    public static void main(String[] args) {
        b sc1 = new b();
        sc1.a1();
        sc1.b1();
        c sc2 = new c();
        sc1.a1();
        sc2.c1();
    }
}

