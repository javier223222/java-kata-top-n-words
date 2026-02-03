import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

import org.example.WordFrequencyKata;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class TopNWordsKataTest {
    private final WordFrequencyKata kata=new WordFrequencyKata();
    private static void assertEntry(Map.Entry<String,Integer> entry,String word,int count){
        assertEquals(word,entry.getKey());
        assertEquals(count,entry.getValue());
    }
    private static void assertEntries(List<Map.Entry<String,Integer>> actual,Object[][] expected){
        assertEquals(expected.length,actual.size(),"Unexpected result size");
        for (int i=0;i<expected.length;i++){
            String w=(String) expected[i][0];
            int c=(Integer) expected[i][1];
            assertEntry(actual.get(i),w,c);

        }
    }
    @Test
    @DisplayName("Count the frequency and sort by frequency in descending order.")
    void shouldCountAndSortByFrequencyDesc(){
        String text="apple banana apple orange banana apple";
        List<Map.Entry<String,Integer>> result=kata.topNWords(text,3);
        assertEntries(result,new Object[][]{
                {"apple",3},
                {"banana",2},
                {"orange",1}
        });
    }
    @Test
    @DisplayName("Normalize: lowercase + exclude punctuation")
    void shouldNormalizeLowerCaseAndRemovePunctuation(){
        String text="Hello, hello! HELLO... world; WORLD";
        List<Map.Entry<String,Integer>>result=kata.topNWords(text,2);
        assertEntries(result,new Object[][]{
                {"hello",3},
                {"world",2}
        });
    }
    @Test
    @DisplayName("Ties: same frequency -> alphabetical order ascending ")
    void shouldTieBreakAlphabetically(){
        String text="b a c a b c";
        List<Map.Entry<String,Integer>> result=kata.topNWords(text,3);
        assertEntries(result,new Object[][]{
                {"a",2},
                {"b",2},
                {"c",2}
        });
    }
    @Test
    @DisplayName("If n is less than the number of unique words, return only the top n.")
    void shouldReturnOnlyTopN(){
        String text="a b a c a b";
        List<Map.Entry<String,Integer>> result=kata.topNWords(text,2);
        assertEntries(result,new Object[][]{
                {"a",3},
                {"b",2}
        });
    }
    @Test
    @DisplayName("If n is greater than the number of unique words, return all unique words sorted.")
    void shouldReturnAllWhenNGreaterThanUniqueWords() {
        String text = "x y x";
        List<Map.Entry<String,Integer>> result = kata.topNWords(text, 10);

        assertEntries(result, new Object[][]{
                {"x", 2},
                {"y", 1}
        });
    }
    @Test
    @DisplayName("empty string or blank strings -> empty list")
    void emptyOrBlankTextShouldReturnEmpty() {
        assertTrue(kata.topNWords("", 3).isEmpty());
        assertTrue(kata.topNWords("   \n\t  ", 3).isEmpty());
    }
    @Test
    @DisplayName("String containing only punctuation → empty list")
    void punctuationOnlyShouldReturnEmpty() {
        assertTrue(kata.topNWords("... ,,, !!! ;; --", 5).isEmpty());
    }
    @Test
    @DisplayName("Multiple spaces and line breaks do not affect the count.")
    void shouldHandleMultipleWhitespace() {
        String text = "foo   foo\nbar\tfoo";
        List<Map.Entry<String,Integer>> result = kata.topNWords(text, 2);
        assertEntries(result, new Object[][]{
                {"foo", 3},
                {"bar", 1}
        });
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("text null -> IllegalArgumentException ")
    void nullTextShouldThrow( String text ) {
        assertThrows(IllegalArgumentException.class, () -> kata.topNWords(text, 3));
    }


}
