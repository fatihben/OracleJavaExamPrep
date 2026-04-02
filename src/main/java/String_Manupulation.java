public class String_Manupulation {
    public static void main(String[] args) {

        //yandaki kod bloğunda 10.satıra hangisi eklenidrse Equal yazdırır

        String str1 = "Java";
        String str2 = new String("java");
        str1.toLowerCase();//atama yok str1 yine buyuk harfle baslar
        System.out.println(str1);
        if (str2.equals(str1.toLowerCase())) {//== ile yapılsayıdı negatif olurdu
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }
}