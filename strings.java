public class strings 
{

    public static void main(String args[])
    
    {
        //Declaring browsers uisng multiple string variables
        String browsername = "Chrome";
        String browsername_1 = "Firefox";
        String browsername_2 = "Edge";
        String browsername_3 = "Safari"; 
        System.out.println("Browsername:" + browsername);
        System.out.println("Browsername:" + browsername_1);
        System.out.println("Browsername:" + browsername_2);
        System.out.println("Browsername:" + browsername_3);

         //Declaring browsers uisng array datatype

         System.out.println("**********************************");

        String [] browsernames = {"Chrome","Firefox","Edge","Safari"};
        int i;
        for(i=0;i<4;i++)
        {

            System.out.println("Browsername:" + browsernames[i]);
        }

       
 

    }



}