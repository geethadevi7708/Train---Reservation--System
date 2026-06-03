public class passenger {

    int pnr;
    String name;
    int age;

    public passenger(int pnr, String name, int age) {
        this.pnr = pnr;
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "PNR: " + pnr +
                ", Name: " + name +
                ", Age: " + age;
    }
}