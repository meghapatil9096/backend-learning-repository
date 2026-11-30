package collection.Questions;

import java.util.Arrays;
import java.util.List;

public class EvenNo {

//    Given a list of integers, find out all the even numbers that exist in the list using Stream functions?
    public static void main(String[] args){
        List<Integer> li = Arrays.asList(10,15,8,49,25,98,32);
        li.stream()
                .filter(x->x%2==0)
                .forEach(System.out::println);

    }
}
