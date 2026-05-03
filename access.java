class Account {
    public String name;
    protected String bname;
    int ph;
    private String pw;
    //getters 
    public String getter(){
        return this.pw;
    }
    //setters
    public void setter(String pw){
        this.pw= pw;
    }
}
public class access {
    public static void main(String[] args){
        Account a1 = new Account();
        a1.name = "S R Raghunath";
        a1.bname = "raghunath";
        a1.ph =7699584;
        a1.setter("fahjedsh");
        System.out.println(a1.getter());
    }
}