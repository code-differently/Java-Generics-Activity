import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Write {

    public static void main(String[] args) {

        // Write: Problem 1
        List<Integer> squares = new ArrayList<>();
        squares.add(1);
        squares.add(4);
        squares.add(9);
        squares.add(16);
        squares.add(25);

        System.out.println(squares);

        // Write: Problem 2
        Holder<Integer> numberHolder = new Holder<>(37);
        System.out.println(numberHolder);

        // Write: Problem 3
        Holder<String> cityHolder = new Holder<>("Paris");
        System.out.println(cityHolder);

        // Write: Problem 4
        Map<String, Integer> zipCodes = new HashMap<>();

        // Write: Problem 5
        zipCodes.put("Colorado Springs, Colorado", 80911);
        zipCodes.put("Reynoldsburg, Ohio", 43068);
        zipCodes.put("Rochester, New York", 14617);

        System.out.println(zipCodes);
    }
}