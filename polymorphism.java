public class polymorphism {

    int add(int a,int b){

        return(a+b);
    }

    int add(int a,int b,int c){

        return(a+b+c);
    }
    
    public static void main(String args[])
    {
        polymorphism obj = new polymorphism();
        System.out.println("sum of two numbers:" + " " + obj.add(10,20));
        System.out.println("sum of three numbers:"+ " " + obj.add(10,20,30));

    }




}
