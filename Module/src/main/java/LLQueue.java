public class LLQueue {



    static class queue{
        String first;
        queue rest;
        public queue(String first, queue rest){
            this.first=first;
            this.rest=rest;
        }
    }

    queue front;
    queue rear;
    int size;

    public LLQueue(){
        front=null;
        rear=null;
        size=0;
    }
// returns empty queue
    public static LLQueue empty_queue(){
        return new LLQueue();
    }
// adds value to the queue
    public void enqueue(String val){
        rear= new queue(val,rear);
        size++;
    }

// makes the front linked list
    public void Make_front(){
        queue new_list = null;
        queue current= rear;

        while (current != null){
            queue next = current.rest;
            current.rest=new_list;
            new_list=current;
            current=next;
        }
        front=new_list;
        rear=null;

    }

    public String deqeue(){
        if (front==null){
            Make_front();
        }
        String val= front.first;;
        size--;
        front=front.rest;
        return val;
    }

    public String peek(){
        if (front==null){
            Make_front();
        }
        return front.first;
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size==0;
    }





}
