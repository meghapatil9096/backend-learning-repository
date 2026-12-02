package java8.questions;

import java.util.List;
import java.util.Set;
import java.util.Arrays;
import java.util.HashSet;

public class Distinct {
    public static void main(String[] args){

        //Q find all distinct elements from a list (Remove duplicate)
        List<Integer> li = Arrays.asList(1,2,1,3,4,2,5,4,6);
        Set<Integer> dis = new HashSet<>(li);

        System.out.println(dis);
    }
}
