import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class BTVN_01 {
    public static void main(String[] args) {
        ArrayList<Double> temperatures= new ArrayList<>(Arrays.asList(36.5,40.2,37.0,12.5,39.8,99.9,36.8));
        System.out.println("danh sach nhiet do ban dau :" +temperatures);

        Iterator<Double> iterator= temperatures.iterator();
        while(iterator.hasNext()){
            double temp=iterator.next();
            if (temp<34.0||temp >42.0){
            iterator.remove();
            }
        }
        double sum=0;
        for(double t:temperatures){
            sum+=t;
        }
        double avg= sum/temperatures.size();

        System.out.println("danh sach sau khi loc: "+ temperatures);
        System.out.println("nhiet do trung binh: "+avg);
    }
}
