package org.example;

import java.text.Normalizer;
import java.util.*;

public class WordFrequencyKata {
    public List<Map.Entry<String,Integer>>  topNWords(String text, int n){
        if (text == null) throw new IllegalArgumentException();
        List<Map.Entry<String,Integer>>nWords=new ArrayList<>();
        List<String>words=new ArrayList<String>(Arrays.stream(Normalizer.normalize(text,Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]","").toLowerCase().replaceAll("[\t\n]"," ").split(" ")).map(s -> s.replaceAll("[^a-zA-Z0-9]","")).filter(s->!s.isBlank()).toList());
        for (String word : words) {
            int countFrequency=0;
            if(nWords.stream().filter(stringIntegerEntry -> stringIntegerEntry.getKey().equals(word)).toList().stream().findFirst().isPresent()) continue;
            for (String s : words) {
                if (word.equals(s)) {
                    countFrequency+=1;
                }
            }
            Map<String,Integer> map=new HashMap<>();
            map.put(word,countFrequency);
            nWords.addAll(map.entrySet());
        }
        return nWords.stream().sorted(Comparator.comparingInt(Map.Entry<String,Integer>::getValue).reversed().thenComparing(Map.Entry::getKey)).limit(n).toList();

    }
}
