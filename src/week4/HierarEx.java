package week4;

class Mom{
    int height(){
    return 7;
    }

}

class Sister extends Mom{
    int height(){
        return 6;
    }
}

class Brother extends Mom{
    int height(){
        return 9;
    }
}


public class HierarEx {
    public static void main(String[] args) {
        Brother obj = new Brother();
        Sister obj1 = new Sister();
        Mom obj2 = new Mom();
        System.out.println(obj.height());
    }
}
