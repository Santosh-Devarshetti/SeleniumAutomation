public class mobileautomationtest {

    public static void main(String[] args)

    {
        androidautomation obj1 = new androidautomation();
        iosautomation obj2 = new iosautomation();
        obj1.launchapp();
        obj1.login();
        obj2.launchapp();
        obj2.login();

    }

}
interface mobileautomation {

    void launchapp();

    void login();

}

class androidautomation implements mobileautomation {

    public void launchapp() {
        System.out.println("Android application launched successfully");

    }

    public void login() {
        System.out.println("Android application logged in successfully");

    }

}

class iosautomation implements mobileautomation {

    public void launchapp() {
        System.out.println("IOS application launched successfully");

    }

    public void login() {
        System.out.println("IOS application logged in successfully");

    }

}

