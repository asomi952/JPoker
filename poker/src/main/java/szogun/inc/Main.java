package szogun.inc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
            List<List<String>> listOfStrings = new ArrayList<>();
            List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
            listOfStrings.add(list);
            list= new ArrayList<>(Arrays.asList("D", "E", "F"));

            listOfStrings.add(list);
            list.clear();
            System.out.println("Updated List: " + listOfStrings);

    }
}
