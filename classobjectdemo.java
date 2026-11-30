public class classobjectdemo {
    public static void main(String args[]) {
        mobile obj1 = new mobile();
        obj1.displaydetails();

    }
}

class mobile {

    String mobilebrand = "Samsung";
    String mobilemodel = "A22";

    void displaydetails() {
        System.out.println("Mobile brand name is:" + mobilebrand);
        System.out.println("Mobile model name is:" + mobilemodel);

    }

}


