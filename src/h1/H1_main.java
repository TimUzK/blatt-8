package h1;

public class H1_main {
    public static void main(String[] args) {
        Bruch b = new Bruch(1,2);
        System.out.println("Bruch erstellt: " + b);
        b.shorten();
        System.out.println("Bruch gekürzt: " + b);

        Bruch c = new Bruch(1000000000,2000000000);
        System.out.println(b.hasSameValueAs(c));
    }
}
