import java.util.ArrayList;
import java.util.List;

public class Lists {
    public static void main(String[] args) {

        List<String> list= new ArrayList<>();
        list.add("one");
        list.add("two");
        //list.add(7); String olarak tanımlanan liste integer ekleyemeyiz.
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        ArrayList<Integer> values=new ArrayList<>();
        values.add(4);
        values.add(5);
        values.set(1,6);
        values.remove(0);
        for (int i = 0; i < values.size(); i++) {
            System.out.println(values.get(i));
        }
    }
}
