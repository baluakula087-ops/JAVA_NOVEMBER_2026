package package_week5;

class Worker{
    int id;
    String name;

    public Worker(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Worker{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class ToStringEx {
    public static void main(String[] args) {

        Worker obj=new Worker(103,"balu");
        System.out.println(obj);

    }
}

