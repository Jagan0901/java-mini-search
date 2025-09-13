package index;

import java.util.*;
import java.util.regex.Pattern;

public class InvertedIndex {
    private final Map<String, Map<Integer, Integer>> postings = new HashMap<>();
    private final Map<Integer, String> docs = new HashMap<>();
    private int docCounter = 0;

    private static final Pattern NON_WORD = Pattern.compile("[^a-z0-9 ]");

    public synchronized int addDocument(String text) {
        int id = ++docCounter;
        docs.put(id, text);
        String[] tokens = tokenize(text);
        for (String t : tokens) {
            if (t.isEmpty()) continue;
            postings.computeIfAbsent(t, k -> new HashMap<>());
            Map<Integer, Integer> freqs = postings.get(t);
            freqs.put(id, freqs.getOrDefault(id, 0) + 1);
        }
        return id;
    }

    public int getDocCount() {
        return docs.size();
    }

    public Optional<String> getDocument(int docId) {
        return Optional.ofNullable(docs.get(docId));
    }

    public Map<String, Map<Integer, Integer>> getPostings() {
        return Collections.unmodifiableMap(postings);
    }

    public static String[] tokenize(String s) {
        if (s == null) return new String[0];
        String cleaned = NON_WORD.matcher(s.toLowerCase()).replaceAll(" ");
        String[] parts = cleaned.trim().split("\s+");
        if (parts.length == 1 && parts[0].isEmpty()) return new String[0];
        return parts;
    }

    public Map<Integer, Double> queryRanked(String query) {
        TfIdfRanker ranker = new TfIdfRanker(this);
        return ranker.score(query);
    }
}