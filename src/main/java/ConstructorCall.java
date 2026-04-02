public class ConstructorCall {

    int x=10, y;
    ConstructorCall(){
        System.out.println(x*y);
    }

    ConstructorCall(int x, int y){
this();
this.x=x;
this.y=10;
        System.out.println(x*y);
    }
    ConstructorCall(int x, int y, int z){
this (y,z);
this.x=x;
this.y=y;
        System.out.println(x*z);
    }

    public static void main(String[] args) {
        ConstructorCall cc=new ConstructorCall(3,4,5);
        System.out.println(cc.x*cc.y);
    }
}
