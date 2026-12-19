package week3.stringtut;

public class StringEx {
    public static void main(String[] args) {
        String s = new String("siddhu");
        String s1 = new String("siddhu") ;
        System.out.println(s==s1);
        System.out.println(s1.equals(s) );
    }
}
/*
String is immutable , it creates new object
2 ways to create object

1) String Literal
2) new keyword

== checks address references
.equals check content value

 */