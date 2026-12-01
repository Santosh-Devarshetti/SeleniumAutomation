public class arrays {
    public static void main(String[] arg) {
        String[] empname = { "santosh", "kavya", "srinivasulu", "pradeep","srinivasmani" };
        int i;

        //for (i = 0; i < empname.length; i++) 
        for(String name:empname)
        {

            System.out.println(name);
        }

        arrayops obj = new arrayops();
        obj.operations(empname);

    }
}

class arrayops

{
    void operations(String[] empname )
    {
        empname[1]= "Madhumati";
         System.out.println("********************************");
        //System.out.println(empname[1]);
        for(String name:empname)
        {

            System.out.println(name);
        }

    }



}