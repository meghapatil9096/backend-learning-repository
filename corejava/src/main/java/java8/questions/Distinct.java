package java8.questions;

import java.util.List;
import java.util.Set;
import java.util.Arrays;
import java.util.HashSet;
import java.util.stream.Collectors;

public class Distinct {
    public static void main(String[] args){

        //Q find all distinct elements from a list (Remove duplicate)
        List<Integer> li = Arrays.asList(5,2,3,5,9,5,4);

//        it will not maintain insertion order
        Set<Integer> dis = new HashSet<>(li);
        System.out.println(dis);

//        it will maintain insertion order
        List<Integer> Dis = li.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("maintain insertion order : "+Dis);

    }
}
