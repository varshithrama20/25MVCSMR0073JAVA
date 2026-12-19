package week4;

class Baap{
    int height(){
       return 6;
    }
}
class Beta extends Baap{
    int height(){
        return 7;
    }

}

public class InheritanceEx {
    public static void main(String[] args) {
        Beta obj= new Beta();
        System.out.println(obj.height());
    }
}
/*
Inheritence
accquiring properties and methods from one class to another class
total 5
single
Multi Level
Hierarchial
Java doesn't support Multiple & hybrid
 */