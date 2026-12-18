package package_week4;

class NagendraGoud{

    int height(){
        return 6;
    }

}
class Nagendra extends NagendraGoud{
    int height(){
        return 57;
    }

}


public class InheritanceEx {
    public static void main(String[] args) {

        Nagendra obj=new Nagendra();
        System.out.println(obj.height());

    }
}
/*
Inheritance
acquiring properties & methods from 1 class to another class
total 5

single
multi level
Hierarchial

java dosn't support multiple&Hybrid
 */






