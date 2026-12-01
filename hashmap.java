import java.util.HashMap;
public class hashmap {
    public static void main(String args[]){
        HashMap<String,String> credentials = new HashMap<>();
        credentials.put("username","admin");
        credentials.put("password","admin123");
        credentials.put("platform","IOS");

        System.out.println(credentials.get("username"));
        System.out.println(credentials.get("password"));
        System.out.println(credentials.get("platform"));


    }
    
}
