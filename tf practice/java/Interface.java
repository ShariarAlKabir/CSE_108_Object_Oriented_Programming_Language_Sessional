interface Myinterface {
    void call(String msg);
}
class myclass1 implements Myinterface {
    public void call(String msg) {
        System.out.println(msg+" : "+msg.length());
    }
}
class myclass2 implements Myinterface {
    public void call(String msg) {
        System.out.println(msg.length()+" : "+msg);
    }
}
public class Interface{
    public static void main(String[] args) {
        myclass1 mc1=new myclass1();
        myclass2 mc2=new myclass2();
        Myinterface ref;
        ref=mc1;
        ref.call("Hello");
        ref=mc2;
        ref.call("Hello");
    }
}
