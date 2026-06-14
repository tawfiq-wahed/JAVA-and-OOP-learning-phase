
class bank {
     private String name;
     private int age ;
     bank (String name ,int age)
    {
        this.name=name;
        this.age = age;
    }
    void display()
    {
        System.out.println(name+" "+age);
    }

}
public class main {
    public static void main(String[] args) {

        bank s1 = new bank("tawfiq", 21);
        s1.display();
    }
}