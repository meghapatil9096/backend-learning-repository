package java8.questions;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaxValue {
    public static void main(String[] args){
        //Q find the maximum number in list
        List<Integer> li = Arrays.asList(1,20,3,4,5);
//        we can find this way also
        long max = li.stream()
                .reduce(0,(a,b)->Integer.max(a,b));
        System.out.println(max);

        Optional<Integer> Max = li.stream()
                .reduce(Integer::max);
        System.out.println("2nd way : "+Max);
    }
}
