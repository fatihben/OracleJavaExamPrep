public class DoWhile {
    public static void main(String[] args) {
       boolean keepGoing=true;
       int result=15, i=10;
       do {
           i--;
           if(i==8) keepGoing=false;
           result-=2;
       }while (keepGoing);
        System.out.println(result);

        int m=9, n=1, x=0;
        do {
            m--;
            n+=2;
            x+=m+n;
        } while (m>n);
        System.out.println(x);
    }
}
