package java8.questions;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumSq {
    public static void main(String[] args){
        //Q Sum of Squares of even number in list
        List<Integer> li = Arrays.asList(1,2,3,4,5);
        Optional<Integer> sumSq = li.stream()
                .filter(n->n%2==0)
                .map(n->n*n)
                .reduce(Integer::sum);
        System.out.println(sumSq);
        System.out.println(sumSq.get());
    }
}
