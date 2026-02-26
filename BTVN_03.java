import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BTVN_03 {
    public static <T> List<T> findCommon(List<T> list1, List<T> list2) {
List<T> result =new ArrayList<>();
for (T item:list1){
    if (list2.contains(item)){
        result.add(item);
    }
}
return result;
    }

    public static void main(String[] args) {
        List<Integer> a1= Arrays.asList(101,102,105);
        List<Integer> b1=Arrays.asList(102,105,108);
        System.out.println(findCommon(a1,b1));

        List<String> a2=Arrays.asList("DN01", "DN02","DN03");
        List<String> b2=Arrays.asList("DN02","DN04");
        System.out.println(findCommon(a2,b2));
    }
}

