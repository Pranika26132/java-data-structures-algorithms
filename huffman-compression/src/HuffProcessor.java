import java.util.PriorityQueue;

/**
 * Although this class has a history of several years,
 * it is starting from a blank-slate, new and clean implementation
 * as of Fall 2018.
 * <P>
 * Changes include relying solely on a tree for header information
 * and including debug and bits read/written information
 * 
 * @author Owen Astrachan
 *
 * Revise
 */

public class HuffProcessor {

	private class HuffNode implements Comparable<HuffNode> {
		HuffNode left;
		HuffNode right;
		int value;
		int weight;

		public HuffNode(int val, int count) {
			value = val;
			weight = count;
		}
		public HuffNode(int val, int count, HuffNode ltree, HuffNode rtree) {
			value = val;
			weight = count;
			left = ltree;
			right = rtree;
		}

		public int compareTo(HuffNode o) {
			return weight - o.weight;
		}
	}

	public static final int BITS_PER_WORD = 8;
	public static final int BITS_PER_INT = 32;
	public static final int ALPH_SIZE = (1 << BITS_PER_WORD); 
	public static final int PSEUDO_EOF = ALPH_SIZE;
	public static final int HUFF_NUMBER = 0xface8200;
	public static final int HUFF_TREE  = HUFF_NUMBER | 1;

	private boolean myDebugging = false;
	
	/**
	 * Create a HuffProcessor with debugging off
	 */
	public HuffProcessor() {
		this(false);
	}
	
	/**
	 * Create a HuffProcessor with debugging specified
	 * @param debug true if debugging on, else false
	 */
	public HuffProcessor(boolean debug) {
		myDebugging = debug;
	}

	/**
	 * Compresses a file. Process must be reversible and loss-less.
	 *
	 * @param in
	 *            Buffered bit stream of the file to be compressed.
	 * @param out
	 *            Buffered bit stream writing to the output file.
	 */
	public void compress(BitInputStream in, BitOutputStream out) {
    int[] counts = getCounts(in);
    HuffNode root = makeTree(counts);

    String[] encodings = new String[ALPH_SIZE + 1];
    makeEncodings(root, "", encodings);

    out.writeBits(BITS_PER_INT, HUFF_TREE);
    writeTree(root, out);

    in.reset();

    while (true) {
        int value = in.readBits(BITS_PER_WORD);
        if (value == -1) {
            break;
        }
        writeCode(encodings[value], out);
    }

    writeCode(encodings[PSEUDO_EOF], out);
    out.close();
}

	/**
	 * Decompresses a file. Output file must be identical bit-by-bit to the
	 * original.
	 *
	 * @param in
	 *            Buffered bit stream of the file to be decompressed.
	 * @param out
	 *            Buffered bit stream writing to the output file.
	 */
	public void decompress(BitInputStream in, BitOutputStream out) {
    int magic = in.readBits(BITS_PER_INT);

    if (magic != HUFF_TREE) {
        throw new HuffException("Invalid magic number");
    }

    HuffNode root = readTree(in);
    HuffNode current = root;

    while (true) {
        if (isLeaf(current)) {
            if (current.value == PSEUDO_EOF) {
                break;
            }

            out.writeBits(BITS_PER_WORD, current.value);
            current = root;
        } else {
            int bit = in.readBits(1);

            if (bit == -1) {
                throw new HuffException("Missing PSEUDO_EOF");
            }

            if (bit == 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
    }

    out.close();
}
private boolean isLeaf(HuffNode node) {
    return node.left == null && node.right == null;
}

private HuffNode readTree(BitInputStream in) {
    int bit = in.readBits(1);

    if (bit == -1) {
        throw new HuffException("Invalid tree");
    }

    if (bit == 0) {
        HuffNode left = readTree(in);
        HuffNode right = readTree(in);

        return new HuffNode(0, 0, left, right);
    } else {
        int value = in.readBits(BITS_PER_WORD + 1);

        if (value == -1) {
            throw new HuffException("Invalid leaf");
        }

        return new HuffNode(value, 0, null, null);
    }
}

private int[] getCounts(BitInputStream in) {
    int[] counts = new int[ALPH_SIZE];

    while (true) {
        int value = in.readBits(BITS_PER_WORD);
        if (value == -1) {
            break;
        }
        counts[value]++;
    }

    return counts;
}

private HuffNode makeTree(int[] counts) {
    PriorityQueue<HuffNode> pq = new PriorityQueue<>();

    for (int i = 0; i < counts.length; i++) {
        if (counts[i] > 0) {
            pq.add(new HuffNode(i, counts[i]));
        }
    }

    pq.add(new HuffNode(PSEUDO_EOF, 1));

    while (pq.size() > 1) {
        HuffNode left = pq.remove();
        HuffNode right = pq.remove();

        HuffNode parent = new HuffNode(
            0, left.weight + right.weight, left, right
        );

        pq.add(parent);
    }

    return pq.remove();
}
private void makeEncodings(HuffNode root, String path,
                           String[] encodings) {
    if (isLeaf(root)) {
        encodings[root.value] = path;
        return;
    }

    makeEncodings(root.left, path + "0", encodings);
    makeEncodings(root.right, path + "1", encodings);
}


private void writeTree(HuffNode root, BitOutputStream out) {
    if (root == null) {
        return;
    }

    if (isLeaf(root)) {
        out.writeBits(1, 1);
        out.writeBits(BITS_PER_WORD + 1, root.value);
    } else {
        out.writeBits(1, 0);
        writeTree(root.left, out);
        writeTree(root.right, out);
    }
}
private void writeCode(String code, BitOutputStream out) {
    for (int i = 0; i < code.length(); i++) {
        out.writeBits(1, code.charAt(i) - '0');
    }
}
}