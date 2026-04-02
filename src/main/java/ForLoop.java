public class ForLoop {
    public static void main(String[] args) {
        for (int i = 0; i < 10; ) {
            i=++i;//i=i++ olmaz post increment olduğu için sonsuz döngüye girer
            System.out.println("Hello World");
        }
    }
}
