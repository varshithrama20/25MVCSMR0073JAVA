package week2;

class Students {
    int roll=25;
    int age=20;

    void study(){
        System.out.println("Student is studying");
    }
    void display(){
        System.out.println("Student is "+age +" years old");
        System.out.println("student roll_no is"+roll);
    }
}

public class obj_class {
    public static void main(String[] args) {

        Students obj =new Students();



    }
}