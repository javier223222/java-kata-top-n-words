package org.example;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        WordFrequencyKata wordFrequencyKata =new WordFrequencyKata();
        String[] inputs = {"apple banana apple orange banana apple",
                        "Hello, hello! HELLO... world; WORLD",
                        "b a c a b c",
                        "a b a c a b",
                        "x y x",
                        "a a b",
                        "   \n\t  ",
                        "... ,,, !!! ;; --",
                        "foo   foo\nbar\tfoo"};
        Arrays.stream(inputs).forEach(s -> {
             wordFrequencyKata.topNWords(s,3).forEach(System.out::println);
            System.out.println();
        });

    }
}