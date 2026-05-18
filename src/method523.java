class cars
{
    public void nexon(){
        String colour = "white";
        int regnum = 12345;
        System.out.println("nexon"+colour+regnum);
    }

        public void benz(){
        String colour="black";
        String fuel="diesel";
        System.out.println("benz"+colour+fuel);

    }

    }

public class method523 {
        public static void main(String[] args) {
            cars obj=new cars();
            obj.nexon();
            obj.benz();
        }
}

