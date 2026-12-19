package week3;


public class constructorEx {
    int id;
    String name;
    int age;
    constructorEx(int id, String name) {
        this.id = id;
        this.name = name;

    }
    constructorEx(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(id + " " + name + " " + age);
    }
    public static void main(String[] args) {
        constructorEx obj = new constructorEx(111, "Karan");

        constructorEx obj2 = new constructorEx(222, "Aryan", 25);
        obj.display();
        obj2.display();

    }

}