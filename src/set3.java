import java.util.LinkedHashSet;

public class set3 {
    public static void main(String[] args) {
        LinkedHashSet<Integer> h = new LinkedHashSet<>();
        h.add(10);
        h.add(51);
        h.add(2);
        h.add(20);
        System.out.println(h);
        h.remove(51);
        System.out.println(h);
        System.out.println(h.isEmpty());
        System.out.println(h.size());
        h.clear();
        System.out.println(h);

    }
}
