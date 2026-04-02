public class Cons {
    public static int lenght=0;

}
class ConsLenght{
    static Cons cons1=new Cons();
    static Cons cons2=new Cons();
    static {
        System.out.println(cons1.lenght);
    }

    public static void main(String[] args) {
        cons1.lenght=2; //ilk önce 2 değeri alır
        cons2.lenght=8;//sonr 8 değeri alır ve obje değeri kalıcı olarak değişir ve 8 olur
        System.out.println(cons1.lenght);//cons1 değeri de 8 olarak kalııc olarak değişmiştir
    }
}//Static bloklar main metodddan bile önce çalışır
