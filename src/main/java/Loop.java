public class Loop {
    private static int $;
    public static void main(String[] args) {
        String a_b;
        System.out.println($);//class seviyesinde oldugu için java değer atar

     //System.out.println(a_b);//class seviyesinde olduğu için değer atamadan yazdırmaya izin vermiyor

        int sayi=0;
        int sum=0;
        for ( sayi = 3; sayi >1 ; sayi/=sayi++) {
            sum+=sayi;
            System.out.println(sum);
        }
    }
}
