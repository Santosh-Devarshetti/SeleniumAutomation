public class loops

{
    public static void main(String args[]) {

        int i, j;
        for (i = 1; i <= 5; i++) {
            System.out.println("Browser iteration:" + i);

        }

        for (i = 1; i < 5; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        int k = 10;

        while (k <= 15) {

            System.out.println(k);
            k++;
        }

    }

}
