package package_week4;
class GoogleAccount{
    private int id;
    private String pwd;

    public int getId() {
        return id;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }
}

public class GoogleEx {
    public static void main(String[] args) {
        GoogleAccount obj = new GoogleAccount(103, "7733");

        System.out.println(obj.getId());

        obj.setPwd("3377");
    }
}