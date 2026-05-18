import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class list2 {
    public static void main(String[] args)
    {
        List<String> l = new LinkedList<>();
        l.add("abhi");
        l.add("ramu");
        System.out.println(l);
        l.add(2, "seenu");
        System.out.println(l);
        l.addFirst("chandu");
        System.out.println(l);
        l.set(3,"vandu");
        System.out.println(l);
        l.get(2);
        System.out.println(l);
        l.removeFirst();
        System.out.println(l);
        l.removeLast();
        System.out.println(l);
        System.out.println(l.isEmpty());
        System.out.println(l.contains("lucky"));
        System.out.println(l.indexOf("lucky"));
        System.out.println(l.reversed());
        System.out.println(l.equals("lucky"));
        l.clear();
        System.out.println(l);


    }
    }