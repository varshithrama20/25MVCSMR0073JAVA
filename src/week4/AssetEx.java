package week4;

class Rbp{
    int asset(){
        return 500000;
    }
}
class Vr extends Rbp{
    int asset(){
        return 600000;
    }
}
public class AssetEx {
    public static void main(String[] args) {

        Rbp obj=new Rbp();
        System.out.println(obj.asset());

        Vr obj1 = new Vr();
        System.out.println(obj1.asset());
    }
}
