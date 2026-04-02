public class StringManupulation {
    public static void main(String[] args) {
        String numbers="012345678";
        System.out.println(numbers.substring(1,3));
        System.out.println(numbers.substring(7,7));//BOŞ SATIR YAZDIRIR

        System.out.println(numbers.substring(7));

        String s="purr";
        s.toUpperCase();
        s.trim();
        s.substring(1,3);
        s+=" two"; //ATAMA VAR
        System.out.println(s.length());
        System.out.println(s);
    }
}
