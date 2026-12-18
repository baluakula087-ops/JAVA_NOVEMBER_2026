package package_week2;

class baby{
    String name;
    int age;

    baby(String name){
        this.name=name;

    }
    void cyr(){
        System.out.println("baby is crying");
    }

}

public class BabyEx {
    public static void main(String[] args) {
        baby obj = new baby("rakesh");
        System.out.println(obj.name);

    }
}