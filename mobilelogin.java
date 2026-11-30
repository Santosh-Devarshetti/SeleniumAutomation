/* Requirements:
1. Declare username and password.
2. Check whether credentials are valid.
3. Print login success or failure.
4. Execute the validation five times using a loop.
5. Create a separate method for login validation. */

public class mobilelogin {
    public static void main(String args[]) {
        int i;
        validatecredentials obj1 = new validatecredentials();
        for (i = 1; i <= 5; i++) {
            obj1.validate();

        }

    }
}

class validatecredentials {
    String username = "santoshkumar@gmail.com";
    String password = "santosh@1234";

    void validate() {
        if (username.equals("santoshkumar@gmail.com") && password.equals(("santosh@1234"))) {
            System.out.println("Login is successfull");
        } else {
            System.out.println("Login is failed");
        }

    }

}