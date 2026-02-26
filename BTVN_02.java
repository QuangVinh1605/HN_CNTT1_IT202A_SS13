import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BTVN_02 {
    public static void main(String[] args) {
        ArrayList<String> inputThuoc=new ArrayList<>(Arrays.asList("Paracetamol", "Ibuprofen", "Panadol", "Paracetamol", "Aspirin", "Ibuprofen"));
        List<String> uniqueThuoc= new ArrayList<>();
        for (String thuoc :inputThuoc){
            if(!uniqueThuoc.contains(thuoc)){
                uniqueThuoc.add(thuoc);
            }
        }
        Collections.sort(uniqueThuoc);

        System.out.println("Input: "+inputThuoc);
        System.out.println("Output: "+ uniqueThuoc);

    }
}
