import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class list4{
    public static void main(String[] args)
    {
        Stack<Integer> l = new Stack<>();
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
        l.pop();
        System.out.println(l);
        l.push(5);
        System.out.println(l);




    }
}
