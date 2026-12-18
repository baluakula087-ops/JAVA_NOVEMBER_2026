package package_week2;

class cricket{
    int overs;

    void bowling(){
        System.out.println("bumrah is a bowler");
    }
}

public class cricketEx {
    public static void main(String[] args) {
        cricket obj = new cricket();
        obj.overs=20;
        obj.bowling();

    }
}
