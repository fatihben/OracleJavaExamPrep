import java.util.Arrays;

public class Arrays2 {
    public static void main(String[] args) {
        char []c=new char[2];
        int lenght=c.length; //arrayde parantezsiz string de parantezli ARRAY içim lenght metodu geçerli
        System.out.println(lenght);

        int arr1[]={1,2,053,4};//0 ilebaşlarsak 8 li sisteme çevirir. buda 43 e eşit olur

        int arr2[][]={{1,2,4},{2,2,1},{0,43,2}};
        System.out.println(arr1[3]==arr2[0][2]);
        System.out.println(" "+ (arr1[2]==arr2[2][1]));

        System.out.println(Arrays.deepToString(arr2));

    }
}
