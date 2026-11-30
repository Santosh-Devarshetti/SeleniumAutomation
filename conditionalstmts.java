public class conditionalstmts

{
    public static void main(String args[]) {
        String username = "santosh.abap@gmail.com";
        String password = "Santosh@1234";

        // if(username =="santosh.abap@gmail.com"&& password =="Santosh@12345")
        if (username.equals("santosh.abap@gmail.com") && password.equals("Santosh@1234")) {
            System.out.println("Login was successful");
        } else {
            System.out.println("Login was failed check your credentials");
        }

    }

}