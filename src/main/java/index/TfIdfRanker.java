package index;

import java.util.*;
import java.util.stream.Collectors;

public class TfIdfRanker {
    private final InvertedIndex index;

    public TfIdfRanker(InvertedIndex index) {
        this.index = index;
    }

    public Map<Integer, Double> score(String query) {
        String[] terms = InvertedIndex.tokenize(query);
        Map<Integer, Double> scores = new HashMap<>();
        int N = index.getDocCount();
        if (N == 0 || terms.length == 0) return Collections.emptyMap();

        Map<String, Map<Integer, Integer>> postings = index.getPostings();

        for (String term : terms) {
            if (term.isEmpty()) continue;
            Map<Integer, Integer> posting = postings.get(term);
            if (posting == null) continue;
            int df = posting.size();
            double idf = Math.log((double) N / (double) df);
            for (Map.Entry<Integer, Integer> e : posting.entrySet()) {
                int docId = e.getKey();
                double tf = e.getValue();
                double tfidf = tf * idf;
                scores.put(docId, scores.getOrDefault(docId, 0.0) + tfidf);
            }
        }

        return scores.entrySet().stream()
                .sorted(Map.Entry.<Integer, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a,b) -> a,
                        LinkedHashMap::new
                ));
    }
}