package package_week5;

class Mat{
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class polymorphismEx {
    public static void main(String[] args){
        Mat obj = new Mat();
        int res1 = obj.add(10, 20);
        int res2 = obj.add(10, 20, 30);

        System.out.println(res1);
        System.out.println(res2);

    }
}
/*
Polymorphism - 2 types

CompileTime Polymorphism (method overloading)
Runtime Polymorphism  (method overloading)

CompileTime Polymorphism  (mehtod overloading)
_________________________________
some class
method name should be same
return type should be same
no of parameters should be different
_______________________________________________________
Runtime  Polymorphism   (method overthinking)
________________________________________________________
multiple classes
method name should be same
return type should be same
no of parametersshould be same
 */
