import java.util.HashSet;
public class hashsetdemo {

    public static void main(String[] args)
    {
        HashSet<String> device = new HashSet<>();
        device.add("Android");
        device.add("IOS");
        device.add("Android");
        device.add("IOS");

        System.out.println(device);
        System.out.println(device.size());
    
}
}