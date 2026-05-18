import java.lang.reflect.Array;

public class exception2 {
    public static void main(String[] args)
    {
        int [] array={1,2,3,4,5,6};
        try{
            System.out.println(array[8]);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);
    }
        catch(Exception e) {
            System.out.println("modification not possible");
        }
            

        finally {
            System.out.println("HAI");
        }
    }
}
