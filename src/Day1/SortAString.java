package Day1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortAString {
    //2.	Sort a list of strings alphabetically using lambda

    @FunctionalInterface
    interface sortInterFace {
        List<String> sortAlpha(List<String> names);
    }

    public static void main(String[] args) {
        List<String> names = new ArrayList<>(
                Arrays.asList("Sanjeet", "Zara", "Amit", "Kumar", "Priya" )
        );
        System.out.println("Before Sort: " + names);

        sortInterFace sort = (ListName )->{
            Collections.sort(ListName); ;
            return  ListName  ;
        } ;
         List<String>ans = sort.sortAlpha(names) ;
         for (String val : ans ) {
             System.out.print(val + " ");
         }
    }
}