package staticc;

public class TestPerson {
    static void main(String[] args) {
        Person p1=new Person();
        p1.firstName="张";
        p1.lastName="三";

        Person p2=new Person();
        p2.lastName="四";

        p1.showName();
        p2.showName();
    }
}