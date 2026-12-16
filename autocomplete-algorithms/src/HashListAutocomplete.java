import java.util.*;

public class HashListAutocomplete implements Autocompletor {

    private static final int MAX_PREFIX = 10;
    private Map<String, List<Term>> myMap;
    private int mySize;
    

   

    public HashListAutocomplete(String[] terms, double[] weights) {

		if (terms == null || weights == null) {
			throw new NullPointerException("One or more arguments null");
		}

		if (terms.length != weights.length) {
			throw new IllegalArgumentException("terms and weights are not the same length");
		}
            myMap = new HashMap<>();
		initialize(terms,weights);


	}

   @Override
public void initialize(String[] terms, double[] weights) {
    myMap = new HashMap<>();
mySize = 0;
    for (int i = 0; i < terms.length; i++) {
        String word = terms[i];
        Term t = new Term(word, weights[i]);

        for (int j = 0; j <= Math.min(MAX_PREFIX, word.length()); j++) {
            String prefix = word.substring(0, j);

            if (!myMap.containsKey(prefix)) {
                myMap.put(prefix, new ArrayList<>());
                mySize += BYTES_PER_CHAR * prefix.length();
            }

            myMap.get(prefix).add(t);
            mySize += BYTES_PER_CHAR * word.length() + BYTES_PER_DOUBLE;
        }
    }

    for (List<Term> list : myMap.values()) {
        Collections.sort(list, Comparator.comparing(Term::getWeight).reversed());
    }
}

   @Override
public List<Term> topMatches(String prefix, int k) {
    if(prefix.length()>MAX_PREFIX)
    {
         prefix = prefix.substring(0, MAX_PREFIX);
    }
     if (!myMap.containsKey(prefix))
    {
        return new ArrayList<>();
    }
   
       List<Term> all = myMap.get(prefix);
   List<Term> list = all.subList(0, Math.min(k, all.size()));
   return list;

}

    @Override
    public int sizeInBytes() {
        return mySize;
    }  
}

