public class LinkStrand implements IDnaStrand {

    private class Node {
        String info;
        Node next;

        Node(String x) {
            info = x;
        }

        Node(String x, Node node) {
            info = x;
            next = node;
        }
    }

    private Node myFirst, myLast;
    private long mySize;
    private int myAppends;
    private int myIndex;
    private Node myCurrent;
    private int myLocalIndex;

    public LinkStrand(String dna) {
    initialize(dna);
}

public LinkStrand() {
    this("");
}

    @Override
    public long size() {
        return mySize;
    }

    @Override
    public IDnaStrand append(String dna) {
        Node temp = new Node(dna);
        myLast.next = temp;
        myLast = temp;
        mySize = mySize + dna.length();
        myAppends++;
        return this;
    }

    @Override
    public void initialize(String source) {
        Node temp = new Node(source);
        myLast = temp;
         myFirst = temp;
         mySize=source.length();
        myAppends=0;
        myIndex = 0;
     myCurrent = temp;
   myLocalIndex =0;

    }

    @Override
public String toString() 
{
StringBuilder temp = new StringBuilder();
Node current = myFirst;
while (current != null) 
    {
temp.append(current.info);
current=current.next;

}
return temp.toString();

}

    @Override
    public IDnaStrand getInstance(String source) {
       		return new LinkStrand(source);

    }

    @Override
    public IDnaStrand reverse() {
        LinkStrand temp = new LinkStrand();
        Node current = myFirst;
        Node front = null;
      Node end = null;
int count =0;

while (current != null) 
    {
        StringBuilder sb = new StringBuilder();
        sb.append(current.info);
        sb.reverse();
        Node help = new Node(sb.toString(),front);
        if(count==0)
        {
            end = help;
        }
        front=help;
        current=current.next;
count++;
}

temp.myFirst = front;
temp.myLast = end;
temp.mySize = mySize;
temp.myAppends = myAppends;
temp.myIndex = 0;
temp.myCurrent = front;
temp.myLocalIndex = 0;
return temp;

    }

    @Override
    public int getAppendCount() {
return myAppends;
    }

 @Override
public char charAt(int index) { 

if(index < 0 || index >= mySize)
{
    throw new IndexOutOfBoundsException();
}

if(index < myIndex)
{
    myIndex=0;
    myLocalIndex=0;
    myCurrent=myFirst;
}

while (myLocalIndex >= myCurrent.info.length())
{
    myLocalIndex=0;
    myCurrent = myCurrent.next;
}

while (myIndex != index) { 	 
myIndex++;
myLocalIndex++;

	 
while(myLocalIndex >= myCurrent.info.length()) {
    myLocalIndex=0;
    myCurrent = myCurrent.next;
}
}

return myCurrent.info.charAt(myLocalIndex);
}
}