package app;

import index.InvertedIndex;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.Map.Entry;

/**
 * Improved CLI:
 * - maps docId -> filename for friendly output
 * - supports commands: help, exit, show <docId>
 */
public class Main {
    public static void main(String[] args) {
        InvertedIndex index = new InvertedIndex();
        Map<Integer, Path> idToFile = new HashMap<>();

        System.out.println("Java Mini Search — Inverted Index + TF-IDF");
        Path dataDir = Paths.get("data");
        if (Files.exists(dataDir) && Files.isDirectory(dataDir)) {
            try {
                Files.walk(dataDir)
                        .filter(p -> Files.isRegularFile(p) && p.toString().toLowerCase().endsWith(".txt"))
                        .forEach(p -> {
                            try {
                                String content = Files.readString(p);
                                int id = index.addDocument(content);
                                idToFile.put(id, p.getFileName());
                                System.out.println("Indexed: " + p.getFileName() + " -> docId=" + id);
                            } catch (IOException e) {
                                System.err.println("Failed to read: " + p.getFileName() + " : " + e.getMessage());
                            }
                        });
            } catch (IOException e) {
                System.err.println("Error walking data dir: " + e.getMessage());
            }
        } else {
            System.out.println("No data/ directory found. Create a ./data folder and add .txt files.");
        }

        System.out.println("\nType a query (exit to quit). Type 'help' for commands.");
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            String line;
            try {
                line = sc.nextLine();
            } catch (NoSuchElementException | IllegalStateException ex) {
                break; // input closed
            }
            if (line == null)
                break;
            line = line.trim();
            if (line.isEmpty())
                continue;

            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("quit"))
                break;
            if (line.equalsIgnoreCase("help")) {
                System.out.println("Commands:");
                System.out.println("  <keywords>        Run a query, e.g. `java concurrency`");
                System.out.println("  show <docId>      Print a short snippet of the document");
                System.out.println("  help              Show this help");
                System.out.println("  exit|quit         Exit the app");
                continue;
            }

            if (line.toLowerCase().startsWith("show ")) {
                String[] parts = line.split("\\s+", 2);
                if (parts.length < 2) {
                    System.out.println("Usage: show <docId>");
                    continue;
                }
                try {
                    int id = Integer.parseInt(parts[1]);
                    Optional<String> doc = index.getDocument(id);
                    if (doc.isPresent()) {
                        String text = doc.get();
                        String snippet = text.length() > 500 ? text.substring(0, 500) + "..." : text;
                        System.out.println(
                                "----- doc " + id + " (" + idToFile.getOrDefault(id, Paths.get("unknown")) + ") -----");
                        System.out.println(snippet);
                        System.out.println("----- end -----");
                    } else {
                        System.out.println("No document with id=" + id);
                    }
                } catch (NumberFormatException nfe) {
                    System.out.println("Invalid docId: " + parts[1]);
                }
                continue;
            }

            // treat input as query
            Map<Integer, Double> results = index.queryRanked(line);
            if (results.isEmpty()) {
                System.out.println("No results.");
            } else {
                System.out.println("Results (filename : docId : score):");
                for (Entry<Integer, Double> e : results.entrySet()) {
                    int docId = e.getKey();
                    double score = e.getValue();
                    Path file = idToFile.get(docId);
                    System.out.printf("  %s : %d : %.4f%n", file != null ? file.toString() : "doc", docId, score);
                }
                System.out.println("Tip: use `show <docId>` to view a short snippet.");
            }
        }

        System.out.println("Bye.");
        sc.close();
    }
}
