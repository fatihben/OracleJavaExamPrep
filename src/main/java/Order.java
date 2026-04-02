public class Order {
    String m="m";
    static String value="t";
    static {value+="a";}
    {value+="c";}
    public Order(){
        m="h";
        value +="b";
    }
    public Order (String s){
        value+=s;
        m="k";
    }
    public static void main(String[] args) {
        Order order=new Order("f");
        order=new Order();
        System.out.println(order.value+order.m);
    }
}
