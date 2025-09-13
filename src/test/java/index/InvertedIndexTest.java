package index;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Iterator;
import java.util.Map;

public class InvertedIndexTest {
    @Test
    public void basicIndexAndQueryTest() {
        InvertedIndex idx = new InvertedIndex();
        int d1 = idx.addDocument("java python java");
        int d2 = idx.addDocument("python go rust");
        int d3 = idx.addDocument("java go");
        assertEquals(3, idx.getDocCount());

        Map<Integer, Double> javaResults = idx.queryRanked("java");
        Iterator<Map.Entry<Integer, Double>> it = javaResults.entrySet().iterator();
        assertTrue(it.hasNext());
        assertEquals(d1, it.next().getKey());
    }

    @Test
    public void tokenizeEdgeCases() {
        String[] t = InvertedIndex.tokenize("Hello, WORLD! 123 --- test");
        assertArrayEquals(new String[]{"hello","world","123","test"}, t);
    }
}