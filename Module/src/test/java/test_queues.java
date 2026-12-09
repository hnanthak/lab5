public class test_queues {
    public static void main(String[] args) {
        //LLqueue
        LLQueue queue = LLQueue.empty_queue();

        System.out.println(queue.isEmpty());
        System.out.println(queue.size());

        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        System.out.println(queue.size());
        System.out.println(queue.peek());
        System.out.println(queue.deqeue());
        System.out.println(queue.deqeue());
        System.out.println(queue.deqeue());
        System.out.println(queue.isEmpty());
        queue.enqueue("D");

        System.out.println(queue.deqeue());


        /////AQUWUE
        System.out.println("AQUEU");
        AQueue queue1 = AQueue.empty_queue(3);

        System.out.println(queue1.is_empty()); // true
        System.out.println(queue1.size());     // 0

        queue1.enqueue("A");
        queue1.enqueue("B");
        queue1.enqueue("C");

        System.out.println(queue1.size());
        System.out.println(queue1.Peek());
        System.out.println(queue1.dequeue());
        System.out.println(queue1.dequeue());

        queue1.enqueue("D");
        queue1.enqueue("E");

        System.out.println(queue1.dequeue());
        System.out.println(queue1.dequeue());
        System.out.println(queue1.dequeue());

        System.out.println(queue1.is_empty());



    }
}
