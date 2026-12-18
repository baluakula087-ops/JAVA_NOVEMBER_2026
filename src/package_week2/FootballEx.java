package package_week2;

class football{
    football(){
        System.out.println("constuctor is created");
    }

    int players;

    void kick(){
        System.out.println("playing");

    }
}

public class FootballEx {
    public static void main(String[] args) {
        football obj = new football();
        obj.kick();

    }
}
