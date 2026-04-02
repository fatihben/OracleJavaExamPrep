import java.util.Arrays;

public class ArrayBinary2 {
    public static void main(String[] args) {
        String []fruits={"banana","apple", "pears", "grapes"};

        Arrays.sort(fruits);
        for (int i = 0; i < fruits.length; i++) {
            System.out.print(fruits[i]+" ");

            System.out.println(Arrays.binarySearch(fruits,"banana"));
        }
    }
}
