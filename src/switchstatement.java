public class switchstatement {
    public static void main(String[] args){
        char c='z';
        switch (c)
        {
            case 'R':
                System.out.println("stop");
                break;
            case 'Y':
                System.out.println("be ready");
                break;
            case 'S':
                System.out.println("start");
                break;
            default:
                System.out.println("enter valid colour");
                break;


        }
    }
}
