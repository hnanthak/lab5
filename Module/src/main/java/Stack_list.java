public class Stack_list {
    String First;
    Stack_list Rest;
    Stack_list list;
    public Stack_list(String First, Stack_list Rest){
        this.First=First;
        this.Rest=Rest;
    }


    //Empties the stack
    public static Stack_list empty_Stack(){
         return new Stack_list(null,null);
    }
    // adds to stack
    public Stack_list push(String string){
        list= new Stack_list(string,list);
        return list;
    }
    // removes and returns top element
    public String pop() {
        String first;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        } else {
            first = list.First;
            list = list.Rest;
        }
        return first;
    }

    // returns the top element

    public String peek(Stack_list list) {

        if (list == null) {
            throw new IndexOutOfBoundsException();}
        String first= list.First;
        list=list.Rest;
        return first;
    }

    //returns the number of elelemts

    public int size(Stack_list list){
        Stack_list placeholder = list;
        int List_size=0;
        while (placeholder!=null){
            List_size+=1;
            placeholder=placeholder.Rest;
        }
        return List_size;
    }

    //returns if the stack is empty

    public boolean is_empty(Stack_list list){
        if (list!=null){
            return false;
        }
        else{
            return true;
        }
    }

}
