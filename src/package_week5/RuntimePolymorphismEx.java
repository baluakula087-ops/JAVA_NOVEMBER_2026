package package_week5;

class baluDad{

    void laddu(){
        System.out.println("baluDad won");

    }
}

class balu extends  baluDad{
    void laddu() {
        System.out.println("baluDad won");
    }

    void jumka() {
        System.out.println("lakme jumka");
    }

}


public class RuntimePolymorphismEx {
    public static void main(String[] args){

//        baluDad obj1 = new baluDad();
//        balu obj2 = new balu();

        baluDad obj = new balu();
        obj.laddu();


    }
}

/*
 baluDad obj = new balu();
 reference          actual object
 */
