package se.EmmaAlmer.demo_1;

import javax.validation.constraints.NotBlank;
import java.util.List;

public class Main {

    @NotBlank
    public static void main(String[] args) {

        List<String> names = List.of("Alice", "Bob", "Charlie");

        int day = 3;
        String result = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            //Vad händer här?
            default -> "Unknown";
        };
        System.out.println(result);

        //problem pga gammal version
    }
}
