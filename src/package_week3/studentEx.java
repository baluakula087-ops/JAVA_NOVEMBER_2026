package package_week3;

class student{
    int id;
    String name ;

    public student() {
    }

    public student(String name, int id) {
        this.name = name;
        this.id = id;
    }
    void display(){
        System.out.println(id);
        System.out.println(name);
    }
}
public class studentEx {
    public static void main(String[] args) {
        student obj = new student();
        student obj1 = new student("balu", 1);

        obj.display();
        obj1.display();

    }
}



