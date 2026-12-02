package java8.questions;

import java.util.Arrays;
import java.util.List;

public class SumOfEven {
    public static void main(String[] args){
        // Q. Find Sum of even number in list
        List<Integer> li = Arrays.asList(1,2,3,4,5,6,7,8);
        long sumOfEven = li.stream()
                .filter(n->n%2==0)
                .reduce(0,(a,b)->a+b);
        System.out.println(sumOfEven);
    }
}
