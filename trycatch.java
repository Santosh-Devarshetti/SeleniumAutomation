public class trycatch {

    public static void main(String[] args)
    {
       try{
             int i =10;
             int result;
             result = i/0;
             
             System.out.println(result);
         } catch(ArithmeticException e)
         {
            System.out.println("Cannot divide by zero");

         }
         
         System.out.println("Program execution completed");

    }    
}
