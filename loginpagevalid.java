class baseclass {
    void login() {
        System.out.println("logged in successfully");
    }

    void logout() {
        System.out.println("Logged out successfully");
    }
}

public class loginpagevalid extends baseclass {
    public static void main(String args[]) {

        loginpagevalid obj = new loginpagevalid();
        obj.login();
        obj.logout();
    }
}
