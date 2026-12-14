import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReverseArrayJava {
    public static void main(String[] args) {
        //1.Create adynamic list to store the numbers
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        //Print the original array order
        System.out.println("Original array:"+numbers);
        //2.Core magic:directly use the built-in reverse method from Collections
        Collections.reverse(numbers);
        //3.Print the reverse array
        System.out.println("Reversed array:"+numbers);
    }
}
