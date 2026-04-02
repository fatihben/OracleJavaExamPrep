import java.util.Arrays;

public class ArrayBinary {
    public static void main(String[] args) {

        int [] random={16,-41,112,10,-110};
Arrays.sort(random);
        int x=16;
        int y= Arrays.binarySearch(random,x); //arrayde X değeri aratılıyor.
        System.out.println(y);      //sort metodu uygulanmadığı için doğru da verebilir yanlış da

    }
}
