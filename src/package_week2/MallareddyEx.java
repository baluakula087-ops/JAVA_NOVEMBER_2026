package package_week2;

class vishwa{
    vishwa(){
        System.out.println("constructor is created");
    }
    int students;
    int teachers;


    void teaching(){
        System.out.println(teachers);
    }

}

public class MallareddyEx {
    public static void main(String[] args) {
        vishwa college = new vishwa();
        college.teachers=80;
        college.teaching();

    }
}

