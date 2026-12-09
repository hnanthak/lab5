import java.util.ArrayList;
public class Array_list {

    String[] array;
    Array_list list;
    int size=0;

    public Array_list(String[] array){
        this.array=array;
    }
    //epties the stack
    public Array_list empty_stack(String[] array){
        list=new Array_list(new String[0]);
        return list;
    }

    //accepts a string and pushes it into the stack
    public Array_list push(String new_string) {
        if (size == array.length) {
            String[] newArray = new String[Math.max(1, array.length * 2)];

            for (int i = 0; i < size; i++) {
                newArray[i] = array[i];
            }

            array = newArray;
        }

        array[size] = new_string;
        size++;

        return this;
    }

    public String pop(Array_list list){
        if (size == 0) {
            throw new IllegalStateException("Stack is empty");
        }

        String value = array[size - 1];
        array[size - 1] = null;
        size--;

        return value;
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
