/**
 * Finds the two Person201 objects that are farthest apart.
 * 
 * @author Pranika Kumar
 */
public class Person201Farthest {



    public static void main(String[] args) throws Exception {
        String file = "data/foodlarge.txt";
        double max = 0;
        Person201 a = null;
        Person201 b = null;

    Person201[] people = Person201Utilities.read(file);

        for (Person201 p : people) {
            for (Person201 p1 : people)
            {   
                double d = Person201Utilities.distance(p,p1);
                if(d>max)
                {
                    max=d;
                    a =p;
                    b=p1;
                }
            }
        }
        System.out.printf("farthest distance is %3.2f between %s and %s\n",max,a.name(),b.name());

    }















    public static void main(String[] args) throws Exception {
        String file = "data/foodlarge.txt";
        double max = 0;
        Person201 a = null;
        Person201 b = null;

        String largeFileName = "data/foodlarge.txt";
        Person201[] people = Person201Utilities.read(largeFileName);

        for (int j = 0; j < people.length; j++) {
            for (int k = j + 1; k < people.length; k++) {
            double d = Person201Utilities.distance(people[j], people[k]);
                if (d > max) {
                    max = d;
                    a = people[j];
                    b = people[k];
                }
            }
        }
        System.out.printf("farthest distance is %3.2f between %s and %s\n", max, a.name(), b.name());
    }
}