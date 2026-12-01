class mobile 
{
    void openapp()
    {

        System.out.println(" Open mobile application");

    }
}

class android extends mobile
{
    void openapp()
    {

        System.out.println(" Open android mobile application");

    }

}

class ios extends mobile
{
   void openapp()
    {

        System.out.println(" Open IOS mobile application");

    } 


}

public class mobilelogin_q
{

public static void main(String args[])
{
    mobile obj1 = new android();
    mobile obj2 = new ios();
    obj1.openapp();
    obj2.openapp();

}

}


