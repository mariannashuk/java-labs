package org.example.main;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.regex.Pattern.CASE_INSENSITIVE;
import static java.util.regex.Pattern.UNICODE_CASE;

public class TextReview {

    public static Pattern patternVowels = Pattern.compile("[аеёиоуыэюя]", CASE_INSENSITIVE | UNICODE_CASE);
    public static Pattern patternConsonants = Pattern.compile("[бвгджзйклмнпрстфхцчшщъь]", CASE_INSENSITIVE | UNICODE_CASE);

    public static ArrayList<String> makeSentences(String text)
    {
        Matcher m = Pattern.compile("[^.!?]+[.!?]+").matcher(text);
        ArrayList<String> array = new ArrayList<>();
        while (m.find()) {
            String s = m.group().trim();
            if (!s.isEmpty()) {array.add(s);}
        }
        return array;
    }

    public static int getLettersCount(String sentence, Pattern pattern)
    {
        int count = 0;
        Matcher match = pattern.matcher(sentence);
        while (match.find()) {count++;}
        return count;
    }
}
