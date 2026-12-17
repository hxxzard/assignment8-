
import java.util.Scanner;

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    int getTemperature() {
        return value;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Temperature[] records = new Temperature[n];

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            String city = sc.next();
            int value = sc.nextInt();

            records[i] = new Temperature(city, value);

            if (value > max) {
                max = value;
            }
        }

        for (Temperature t : records) {
            if (t.getTemperature() == max) {
                System.out.println(t.city + " " + t.value);
            }
        }
    }
}
