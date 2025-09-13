# Java Mini Search 🔎 — Inverted Index + TF-IDF

## Overview
A lightweight Java mini search engine built with **Java 17** and **Maven**.  
It demonstrates:
- **Inverted Index** for fast keyword lookups  
- **TF-IDF ranking** for relevant results  
- **Tokenization** and preprocessing  
- **JUnit tests** for reliability  
- **CLI interface** for interactive querying and document preview  

---

## Requirements
- Java JDK 17+
- Apache Maven 3.6+
- (Optional) Visual Studio Code with **Extension Pack for Java**

Verify installation:
```bash
java -version
mvn -v
```

---

## Setup & Build
Clone and build the project:

```bash
# clone repository
git clone https://github.com/Jagan0901/java-mini-search.git
cd java-mini-search

# build + run tests
mvn clean test

# package into a jar
mvn package
```

---

## Run

### Option 1: Run with Maven (exec plugin)
```bash
mvn exec:java -Dexec.mainClass="app.Main"
```

### Option 2: Run with packaged jar
```bash
java -cp target/java-mini-search-1.0-SNAPSHOT.jar app.Main
```

---

## Usage
1. Place `.txt` files inside the `data/` folder.
2. Run the program using one of the commands above.
3. Type queries or commands in the CLI.

Example:
```
Java Mini Search — Inverted Index + TF-IDF
Indexed: doc1.txt -> docId=1
Indexed: doc2.txt -> docId=2
Indexed: doc3.txt -> docId=3

Type a query (exit to quit):
> java
doc1.txt : 1 : 0.4055
doc3.txt : 3 : 0.2027

> programming language
doc1.txt : 1 : 0.8231
doc2.txt : 2 : 0.4472

> show 1
----- doc 1 (doc1.txt) -----
Java is a popular programming language. Java and JVM ecosystem.
----- end -----
```

---

## Features
- Query documents by keywords (ranked with TF-IDF).
- `show <docId>` — view a document’s contents.
- `exit` — quit the CLI.
- Modular OOP design with `InvertedIndex` and `TfIdfRanker`.
- Unit tested with **JUnit 5**.

---

---

## Complexity
- **Indexing**: O(total tokens)  
- **Query (m terms)**: O(m × postingSize)  
- **Space**: O(vocabulary + docs)

---

## Resume/Showcase
Use this project in your resume or LinkedIn:

> **Mini Search Engine — Java**  
> Built a lightweight search engine with inverted index and TF-IDF ranking. Implemented tokenization, ranking, and JUnit tests.  
> GitHub: [https://github.com/Jagan0901/java-mini-search](https://github.com/Jagan0901/java-mini-search)

---

## License
MIT © [Jaganath G]
