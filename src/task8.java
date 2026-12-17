
import java.util.Scanner;

class Fraction {
    int numerator;
    int denominator;

    Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return Math.abs(a);
    }

    Fraction add(Fraction f) {
        int num = numerator * f.denominator +
                f.numerator * denominator;

        int den = denominator * f.denominator;

        int g = gcd(num, den);

        return new Fraction(num / g, den / g);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fraction f1 = new Fraction(sc.nextInt(), sc.nextInt());
        Fraction f2 = new Fraction(sc.nextInt(), sc.nextInt());

        Fraction result = f1.add(f2);

        System.out.println(result.numerator + "/" + result.denominator);
    }
}
