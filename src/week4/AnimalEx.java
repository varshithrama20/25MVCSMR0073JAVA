package WEEK4;
class Tiger{
    void eat(){
        System.out.println(" Simple eating");
    }
    void eat(String Chicken){
        System.out.println(Chicken);
    }
    void eat(int bisleri){
        System.out.println(bisleri);
    }
}
public class AnimalEx {
    public static void main(String[] args) {
        Tiger obj = new Tiger();
        obj.eat();
        obj.eat("Ginger Chicken");
        obj.eat(100);
    }
}