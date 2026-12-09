import java.util.ArrayList;
public class Array_list {

    String[] array;
    Array_list list;

    public Array_list(String[] array){
        this.array=array;
    }
    //epties the stack
    public Array_list empty_stack(String[] array){
        list=new Array_list(new String[0]);
        return list;
    }

    //accepts a string and pushes it into the stack
    public Array_list push(String new_string){

        String[] newArray = new String[array.length + 1];

        // copy old elements
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }


        newArray[array.length] = new_string;

        array = newArray;
        list= new Array_list(array);

        return list;

    }

    public String pop(Array_list list){
        if(list.array.length==0){
            throw new IllegalArgumentException("stack is empty");
        }
        int initial_length= list.array.length-1;
        String First= list.array[initial_length];
        String[] new_array= new String[initial_length];
        for(int i=0;i<new_array.length;i++){
            new_array[i]=list.array[i];
        }
        list.array=new_array;
        return First;
    }

    public String Peek(Array_list list){
        if(list.array.length==0){
            throw new IndexOutOfBoundsException("Index Error");
        }
        return list.array[list.array.length-1];
    }
    public int size(Array_list list){
        return list.array.length;
    }
    public boolean is_empty(Array_list list){
        if(list.array.length==0){
            return true;
        }else{
            return false;
        }
    }





}
