import java.util.ArrayList;
import java.util.List;

public class list1 {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        l.add(10);
        l.add(5);
        System.out.println(l);
        l.add(2, 40);
        System.out.println(l);
        l.addFirst(50);
        System.out.println(l);
        l.set(3,200);
        System.out.println(l);
        l.get(2);
        System.out.println(l);
        l.removeFirst();
        System.out.println(l);
        l.removeLast();
        System.out.println(l);
        System.out.println(l.isEmpty());
        System.out.println(l.contains(100));
        System.out.println(l.indexOf(100));
        System.out.println(l.reversed());
        System.out.println(l.equals(100));
        l.clear();
        System.out.println(l);



    }
}