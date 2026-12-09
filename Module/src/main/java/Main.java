//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{


    public static int time (int t){
        int n=0;
        long duration=0;
        int nums = 0;
        while (t>duration){
            nums= (int)Math.pow(2,n);
            Stack_list stack = Stack_list.empty_Stack();
            long startTime = System.nanoTime();
            for(int i=0;i<nums;i++){
                stack.push ("nums");
            }
            for(int i=nums;i>0;i--){
                stack.pop();
            }
            long endTime = System.nanoTime();

            duration = ((endTime - startTime) / 1000000);  //divide by 1000000 to get milliseconds.
            //IO.println("calling f took "+duration+" milliseconds.\n");
            n=n+1;
        }
        System.out.println("end of runtime");
        return nums/2;
    }

    public static void main(String[] args) {
        System.out.println(time(100));

        System.out.println(time(500));
        System.out.println(time(800));



        System.out.println(time(1000));
    }
}
