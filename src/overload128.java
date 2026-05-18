class abcdef
{
    public void add(int a,int b)
    {
        System.out.println(a+b);

    }
    public void add(int a,int b, int c)
    {
        System.out.println(a+b+c);

    }
}
public class overload128 {
    public static void main(String[] args){
        abcdef obj=new abcdef();
        obj.add(3,4,5);
    }
}
