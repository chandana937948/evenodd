public class grade {
    public static void main(String[] args) {
        char c = 'A';
        switch (c) {
            case 'A':
                System.out.println("first class");
                break;
            case 'B':
                System.out.println("second class");
                break;
            case 'C':
                System.out.println("average");
                break;
            default:
                System.out.println("enter valid grade");
                break;
        }
    }
}



