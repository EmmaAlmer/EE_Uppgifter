package se.EmmaAlmer.demo_1;

import javax.validation.constraints.NotBlank;
import java.util.List;

import static se.EmmaAlmer.demo_1.Test.hej;

public class Main {

    @NotBlank
    public static void main(String[] args) {

        List<String> names = List.of("Alice", "Bob", "Charlie");

        int day = 3;
        String result = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";

            default -> "Unknown";
        };
        System.out.println(result);

        Test test = new Test();
        // getters och setters verkar inte finnas

        int month = 2;
        switch (month){
            case 1:
                System.out.println("januari");
                break;
            case 2:
                System.out.println("februari");
                break;
            default:
                System.out.println("nyår!");
                break;
        }
    }
}
