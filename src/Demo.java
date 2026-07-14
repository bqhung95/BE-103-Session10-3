//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Demo {
    public static void main(String[] args) {
        Computer c = new Computer();

        System.out.println("[Using basePrice only]");
        System.out.println("Final Price = " + c.calculatePrice(1000));
        System.out.println("\n[Using basePrice + tax]");
        System.out.println("Final Price = " + c.calculatePrice(1000,100));
        System.out.println("\n[Using basePrice + tax]");
        System.out.println("Final Price = " + c.calculatePrice(1000,100,50));

    }
}