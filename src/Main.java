public class Main {
    public static void main(String[] args) {


        int y = 40;
        int x = 1;

        x= x + y;
        y= x - y;
        x= -(y - x);

        System.out.println(y);
        System.out.println(x);

        int[] integers = {10,3,4,5,2,34,1};
        int counter=0;
        boolean flag=false;

        for (int i = 0; i < integers.length; i++) {
            for (int j = 0; j < integers.length; j++) {
                if (integers[i] == integers[j]) {
                    counter++;
                }
                if (counter == 2) {
                    flag = true;
                    break;
                }
            }
            counter=0;
        }
        System.out.println(flag);
    }
}
