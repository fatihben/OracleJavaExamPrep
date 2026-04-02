import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Lists2 {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(10,4,-1,5);
        Collections.sort(list);
      Integer array[]=list.toArray(new Integer[4]);
      System.out.println(array[0]);
String [] names={"Tom","Dick","Harry"};
List<String> liste=Arrays.asList(names); //names.asList();
liste.set(0,"Sue");
        System.out.println(names[0]);
    }
}
