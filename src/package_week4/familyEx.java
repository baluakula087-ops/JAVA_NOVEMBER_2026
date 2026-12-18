package package_week4;

class grandmother {
    void chubby(){
        System.out.println("chubbiness");
    }
}
class mother extends grandmother{

}
class son extends mother{

    void chubby(){
        System.out.println("more chubbiness");
    }
}
public class familyEx {
    public static void main(String[] args) {

        son obj = new son();
        obj.chubby();
    }
}



