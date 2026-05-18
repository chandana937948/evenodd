import java.util.PriorityQueue;
import java.util.Queue;

public class queue1 {
    public static void main(String[] args)
    {
        PriorityQueue<Integer> p=new PriorityQueue<>();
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
                System.out.println(p.size());
                System.out.println(p.isEmpty());
               System.out.println( p.contains(7));
               System.out.println(p.equals(8));






    }
}
