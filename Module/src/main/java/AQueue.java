public class AQueue {
    String[] array;
    int front;
    int rear;
    int size;

    public AQueue(int capactity){
        array= new String[capactity];
        front=0;
        rear=0;
        size=0;
    }

    //creates an empty queue

    public static AQueue empty_queue(int capacity){
        return new AQueue(capacity);
    }
    // adds an item to the queue

    public void enqueue(String val){
        if (size==array.length){
            throw new IllegalArgumentException("Queu is full");
        }
        array[rear]=val;
        rear= (rear+1)% array.length;
        size++;
    }

    //removes and returns the element at front

    public String dequeue(){
        if (array[front]==null){
            throw new IndexOutOfBoundsException("no value left to dequeue");
        }
        String value= array[front];
        array[front]=null;
        front=(front+1)%array.length;
        size--;
        return value;

    }

    //returns the element at the fron of the queue
    public String Peek(){
        if (array[front]==null){
            throw new IndexOutOfBoundsException("no value");
        }
        String value= array[front];
        return value;
    }

    //returns size of array
    public int size(){
        return size;
    }

    // returns true when queue has no elements

    public boolean is_empty(){
        return size==0;
    }

}
