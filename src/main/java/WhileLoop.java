public class WhileLoop {
    public static void main(String[] args) {
        int x=0;
        while (x++<10){} //Burada atama yaptığı için x 11'e eşit olur
        //String mesaage=x>10 ? "Greater than" : false;  String'e false ataması yapılmaz bu satırda hata verir
        String mesaage=x>10 ? "Greater than" : "false";

        System.out.println(mesaage+","+x);

        int a=1, b=15;

       // while a<10 while kullanırken parantez olması gerektiğinden bu kod çalışmaz
        while (a<10)
        b--;
        a++;
        System.out.println(a+","+b);
    }
}
