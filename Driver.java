import java.io.File;
import java.io.IOException;

public class Driver {
    public static void main(String[] args) {
        try {
            Polynomial p = new Polynomial();
            System.out.println("p(3) = " + p.evaluate(3));

            double[] c1 = {6, 5};
            int[] e1 = {3, 0};
            Polynomial p1 = new Polynomial(c1, e1);

            double[] c2 = {-2, -9};
            int[] e2 = {4, 0};
            Polynomial p2 = new Polynomial(c2, e2);

            Polynomial s = p1.add(p2);
            System.out.println("s(0.1) = " + s.evaluate(0.1));

            if (s.hasRoot(1))
                System.out.println("1 is a root of s");
            else
                System.out.println("1 is not a root of s");

            Polynomial product = p1.multiply(p2);
            System.out.println("product(1) = " + product.evaluate(1));

            s.saveToFile("poly.txt");
            System.out.println("Polynomial saved to poly.txt");

            File file = new File("poly.txt");
            Polynomial fromFile = new Polynomial(file);
            System.out.println("Polynomial loaded from file evaluates to: " + fromFile.evaluate(2));

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
