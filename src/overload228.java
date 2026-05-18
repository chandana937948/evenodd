class demmo {
    public void area(int side) {
        System.out.println(side * side);
    }

    public void area(int length, int bredth) {

        System.out.println(length * bredth);
    }

    public void area(double radius) {
        System.out.println("area of circle"+(3.14*radius * radius));
    }
}

    public class overload228 {
        public static void main(String[] args) {
            demmo obj = new demmo();
            obj.area(2);
            obj.area(2,3);
            obj.area(3);
        }
    }



