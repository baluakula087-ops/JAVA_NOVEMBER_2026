package package_week4;
class student{
    int sid;
    String Sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0) {
            this.sid = sid;
        }

    }

    public String getSname() {
        return Sname;
    }

    public void setSname(String Sname) {
        this.Sname = Sname;
    }
}
public class EncapsulationEx {
    public static void main(String[] args) {
        student obj = new student();
        obj.setSid(-101);
        obj.setSname("balu");

        System.out.println(obj.sid);
        System.out.println(obj.Sname);

    }
}
/*
Encapsulation

binding data & method together in an single entity
(to protect data through methods)

keep the variable private,
access variables through methods
 */