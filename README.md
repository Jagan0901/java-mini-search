# Java Mini Search — Inverted Index + TF-IDF

## Overview
A compact Java mini search engine demonstrating inverted index, TF-IDF ranking, tokenization, and JUnit tests. CLI indexes text files in `./data` and supports interactive queries.

## Requirements
- Java JDK 17+
- Apache Maven
- (Recommended) Visual Studio Code with "Extension Pack for Java"

## Setup
```bash
mvn compile
mvn test
mvn exec:java -Dexec.mainClass="app.Main"
```

## Usage
1. Put `.txt` files in the `data/` folder.
2. Run queries interactively.
3. Example:
```
> java search
Results (docId : score):
  1 : 0.4055
  3 : 0.2027
```