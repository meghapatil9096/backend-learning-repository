package java8.questions;

import java.util.Arrays;
import java.util.List;

public class Sum {
    public static void main(String[] args){
        // Q. Find Sum/product of all number in list
        List<Integer> li = Arrays.asList(1,2,3,4,5,6);
        long sum = li.stream()
                .reduce(0,(a,b)->a+b);
        System.out.println(sum);

//        reduce is used for stream of multiple value into single stream.
    }
}
