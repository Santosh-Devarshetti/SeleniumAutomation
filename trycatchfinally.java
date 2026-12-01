public class trycatchfinally {

    public static void main(String[] args)
    {
        try
        {
            System.out.println(" Test execution started");

        }
        catch(Exception e){
            System.out.println(" Test execution failed");

        }
        finally{
            System.out.println(" Testing resources closed");
        }
    }
    
}
