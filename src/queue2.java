import java.util.ArrayDeque;
import java.util.PriorityQueue;

public class queue2 {
    public static void main(String[] args)
    {
        ArrayDeque<Integer> p=new ArrayDeque<>();
        p.offer(10);
        p.offer(30);
        p.offer(3);
        System.out.println(p);
        p.poll();
        System.out.println(p);
        p.remove();
        System.out.println(p);
        p.offer(5);
        System.out.println(p);
        p.peek();
        System.out.println(p);
        p.pop();
        System.out.println(p);
        p.push(5);
        System.out.println(p);
        p.push(10);
        p.offerFirst(1);
        System.out.println(p);
        p.offerLast(11);
        System.out.println(p);
        System.out.println(p.size());
        System.out.println(p.isEmpty());
        System.out.println( p.contains(7));
        System.out.println(p.equals(8));
        p.addFirst(6);
        System.out.println(p);
        p.addLast(13);
        System.out.println(p);
        p.offerLast(15);
        System.out.println(p);
        p.peek();
        System.out.println(p);
        p.clear();
        System.out.println(p);

    }
}
