package java8.questions;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FIndFirst {
    public static void main(String[] args){
//        find first greater number than 10 from the list
        List<Integer> num = Arrays.asList(3,5,12,11,23);
        Optional<Integer> first = num.stream()
                .filter(n->n>10)
                .sorted()
                .findFirst();
        System.out.println(first.get());
    }
}
