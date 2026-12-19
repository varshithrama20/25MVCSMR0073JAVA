package week2;

class cricket{
    int over;
    void bowling(){
        System.out.println("Jadeja is bowling");;
    }
}

public class cricketexample {
    public static void main(String[] args) {
        cricket obj=new cricket();
        obj.over=20;
        obj.bowling();
    }
}