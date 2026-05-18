import java.util.HashSet;

public class set1 {
    public static void main(String[] args)
    {
        HashSet<Integer> h=new HashSet<>();
        h.add(2);
        h.add(7);
        h.add(5);
        System.out.println(h);
        h.remove(7);
        System.out.println(h);
        System.out.println(h.size());
        System.out.println(h.isEmpty());
        System.out.println(h.contains(20));
        h.clear();
        System.out.println(h);




    }
}
