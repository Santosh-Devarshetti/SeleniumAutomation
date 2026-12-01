public class arrays_ext {
    public static void main(String args[]) {
        int[] numbers = { 10, 20, 30, 40, 50 };
        int i;
        int result = 35;
        boolean status = false;

        for (i = 0; i < numbers.length; i++) {
            if (numbers[i] == result) {
                status = true;
                break;

            }
           

        }
         if (status) {
                System.out.println("match found in array elements");
            } else {
                System.out.println("match not found in array elements");
            }
    }

}
