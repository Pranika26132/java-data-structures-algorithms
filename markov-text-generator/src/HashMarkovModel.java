import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class HashMarkovModel extends BaseMarkovModel  {

    private HashMap<List<String>,List<String>> myMap;


     public HashMarkovModel(){
        this(3);
     }

    public HashMarkovModel(int size) {
    super(size);
    myMap = new HashMap<List<String>, List<String>>();

}

public void processTraining ()
{
    myMap.clear();

     for(int i=0; i<myWordSequence.size()-myModelSize; i++)
        {
                 ArrayList<String> alist = new ArrayList<String>();
                alist.add(myWordSequence.get(i+myModelSize));



                if(myMap.containsKey(myWordSequence.subList(i,i+myModelSize))) {
                    myMap.get(myWordSequence.subList(i,i+myModelSize)).add(myWordSequence.get(i+myModelSize));}

                    else{
                        myMap.put(myWordSequence.subList(i,i+myModelSize),alist);
                    }
                }

                    
                }

    

    public List<String> getFollows(List<String> context)
    {
        ArrayList<String> follows = new ArrayList<String>();


        if(myMap.containsKey(context))
        {
            return (myMap.get(context));
        }

        else
        {
            return follows;
        }

    }

        
            }


