
# Java Data Structures & Algorithms

A collection of Java projects completed as part of **Duke University's CompSci 201: Data Structures and Algorithms** (Fall 2026). These projects explore object-oriented programming, data structures, algorithm design, graph traversal, probability, and compression.

These are academic assignments, not independent products. Course-provided starter code, tests, data files, and assignment instructions are not included.

## Projects

| Project | Description | Key Concepts |
|---|---|---|
| [P0 – Person Geolocation](person-geolocation/) | Models people and their geographic locations, with tools for calculating distances, finding nearby or farthest individuals, and processing person data from files. | OOP, file parsing, classes, TreeSets, distance calculations |
| [P1 – Markov Text Generator](markov-text-generator/) | Builds probabilistic Markov models from text and generates new text by selecting possible next words or characters based on observed patterns. | Markov models, probability, frequency maps, text generation |
| [P2 – Markov Author Classification](markov-author-classification/) | Uses Markov models to classify text by its likely author through probabilistic likelihood calculations. | HashMaps, log likelihood, smoothing, memoization |
| [P3 – DNA Linked List](dna-linked-list/) | Implements a linked-list representation of DNA strands, supporting operations for appending, accessing, and traversing nucleotide sequences. | Linked lists, nodes, references, interfaces |
| [P4 – Autocomplete Algorithms](autocomplete-algorithms/) | Implements and compares different approaches to finding the highest-weight autocomplete suggestions for a given prefix. | Binary search, comparators, HashMaps, priority queues, benchmarking |
| [P5 – Percolation Simulation](percolation-simulation/) | Simulates water flow through a randomly opened grid using multiple graph traversal approaches to identify connected paths. | Recursive DFS, iterative DFS, BFS, stacks, queues |
| [P6 – Huffman Compression](huffman-compression/) | Implements lossless file compression and decompression using Huffman coding and a frequency-based binary tree. | Greedy algorithms, binary trees, priority queues, bit-level I/O |

## Technical Highlights

### P2 – Markov Author Classification

- Builds vocabulary and word-frequency maps to evaluate text against different author models.
- Calculates log likelihoods to compare how well each model explains an input passage.
- Uses smoothing to handle words or patterns not encountered during training.
- Implements memoization to avoid repeatedly calculating the same probabilities.

### P4 – Autocomplete Algorithms

Implements and compares three approaches to autocomplete:

- **Brute Force:** Scans all terms and uses a priority queue to find the highest-weight matches.
- **Binary Search:** Uses a prefix comparator and `firstIndex` / `lastIndex` searches to efficiently locate matching terms.
- **HashMap:** Precomputes prefix-to-match mappings for faster lookups.

Benchmarks the implementations to compare runtime and memory usage.

### P5 – Percolation Simulation

Simulates water flowing through an N×N grid using three graph traversal approaches:

- **Recursive DFS:** Explores connected neighboring cells recursively.
- **Iterative DFS:** Uses a stack to explore connected cells.
- **BFS:** Uses a queue to explore connected cells level by level.

Compares the approaches to understand their algorithmic and runtime tradeoffs.

### P6 – Huffman Compression

Implements lossless compression and decompression:

- Counts character frequencies and builds a Huffman tree using a priority queue.
- Generates binary encodings based on the resulting tree.
- Reads and writes compressed data at the bit level.
- Serializes the tree and reconstructs it during decompression.
- Uses a `PSEUDO_EOF` marker to identify the end of compressed data.

## Technologies & Skills

**Languages & Tools:** Java, Git, VS Code

**Concepts:** Object-Oriented Programming, Data Structures, Algorithms, Recursion, Graph Traversal, Probability, Algorithm Analysis, Runtime Benchmarking
