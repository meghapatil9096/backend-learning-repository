package java8.questions;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class GreaterCount {
    public static void main(String[] args){

        // Q. count how many numbers are greater than 5 in list
        List<Integer> li = Arrays.asList(1,7,2,9,12,3);
        List<Integer> count = li.stream()
                .filter(i-> i>5)
                .collect(Collectors.toList());

        System.out.println(count);

//        2nd way using count
        long count2 = li.stream()
                .filter(n->n>5)
                .count();
        System.out.println("2nd way to count greater than 5 is "+count2);

    }
}
