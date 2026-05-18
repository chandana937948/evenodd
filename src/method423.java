class abc
{
    public void add(int a,int b)
    {
        System.out.println("addition"+(a+b));

    }
    public int sub(int a,int b)
    {
        return a-b;
    }
    public void mul(int a,int b)
    {
        System.out.println("mul"+(a*b));
    }
    public int div(int a,int b)
    {
        return (a/b);
    }
}
public class method423 {
        public static void main(String[] args) {
            abc obj=new abc();
            obj.add(5,6);
            int r=obj.sub(7,1);
            System.out.println("subtraction"+r);
            obj.mul(5,2);
            int s=obj.div(2,4);
            System.out.println("division"+s);

        }
}
