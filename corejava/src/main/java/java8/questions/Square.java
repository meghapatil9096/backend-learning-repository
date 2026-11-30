package java8.questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Square {
    public static void main(String[] args){
//        Square of each element form list
        List<Integer> num = Arrays.asList(1,2,3,4,5);
        List<Integer> sq = num.stream()
                .map(n->n*n)
                .toList();
        System.out.println(sq);
    }
}
