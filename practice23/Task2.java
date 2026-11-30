package practice23;

public class Task2 {
    private static int passed;
    private static int total;

    private static void check(boolean condition,String name){
        total++;
        if(condition){
            passed++;
            System.out.println(name+": тест пройден");
        }else{
            System.out.println(name+": тест не пройден");
        }
    }

    private static void testQueue(Queue queue){
        check(queue.isEmpty() && queue.size()==0,"пустая очередь");
        check(queue.element()==null && queue.dequeue()==null,"операции на пустой очереди");
        check(!queue.enqueue(null),"добавление null");

        check(queue.enqueue("первый") && queue.enqueue("второй"),"добавление элементов");
        check(queue.size()==2 && !queue.isEmpty(),"размер очереди");
        check("первый".equals(queue.element()) && queue.size()==2,"просмотр первого элемента");

        check("первый".equals(queue.dequeue()) && queue.size()==1,"удаление первого");
        check("второй".equals(queue.dequeue()) && queue.isEmpty(),"удаление последнего");

        check(queue.enqueue(10) && Integer.valueOf(10).equals(queue.dequeue()),"повторное добавление");

        queue.enqueue(20);
        queue.enqueue(30);
        queue.clear();

        check(queue.isEmpty() && queue.size()==0,"очистка");
        check(queue.enqueue("новый") && "новый".equals(queue.dequeue()),"работа после очистки");
    }

    public static void main(String[] args){
        System.out.println("--- ArrayQueue ---");
        testQueue(new ArrayQueue());

        System.out.println("\n--- LinkedQueue ---");
        LinkedQueue queue=new LinkedQueue();
        testQueue(queue);

        for(int i=1;i<=10;i++){
            check(queue.enqueue(i),"добавление "+i);
        }

        check(queue.size()==10,"размер связанной очереди");

        LinkedQueue other=new LinkedQueue();
        other.enqueue("другая");
        check(queue.size()==10 && "другая".equals(other.element()),"независимость экземпляров");

        for(int i=1;i<=10;i++){
            check(Integer.valueOf(i).equals(queue.dequeue()),"удаление "+i);
        }

        check(queue.isEmpty() && queue.size()==0,"очередь опустела");

        System.out.println("\nпройдено тестов: "+passed+" из "+total);
    }
}