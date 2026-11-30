package practice23;

public class Task1 {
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

    private static void testModule(){
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty() && ArrayQueueModule.size()==0,"пустая очередь");
        check(ArrayQueueModule.element()==null && ArrayQueueModule.dequeue()==null,"операции на пустой очереди");
        check(!ArrayQueueModule.enqueue(null),"добавление null");

        for(int i=1;i<=5;i++){
            check(ArrayQueueModule.enqueue(i),"добавление "+i);
        }

        check(!ArrayQueueModule.enqueue(6) && ArrayQueueModule.size()==5,"переполнение");
        check(Integer.valueOf(1).equals(ArrayQueueModule.element()) && ArrayQueueModule.size()==5,"первый элемент");
        check(Integer.valueOf(1).equals(ArrayQueueModule.dequeue()),"удаление 1");
        check(Integer.valueOf(2).equals(ArrayQueueModule.dequeue()),"удаление 2");

        check(ArrayQueueModule.enqueue(6) && ArrayQueueModule.enqueue(7),"циклическое добавление");

        for(int i=3;i<=7;i++){
            check(Integer.valueOf(i).equals(ArrayQueueModule.dequeue()),"удаление "+i);
        }

        check(ArrayQueueModule.isEmpty() && ArrayQueueModule.size()==0,"очередь опустела");

        ArrayQueueModule.enqueue("строка");
        ArrayQueueModule.clear();

        check(ArrayQueueModule.isEmpty() && ArrayQueueModule.size()==0,"очистка");
        check(ArrayQueueModule.enqueue("новый") && "новый".equals(ArrayQueueModule.dequeue()),"работа после очистки");
    }

    private static void testADT(){
        ArrayQueueADT queue=new ArrayQueueADT();
        ArrayQueueADT other=new ArrayQueueADT();

        check(ArrayQueueADT.isEmpty(queue) && ArrayQueueADT.size(queue)==0,"пустая очередь");
        check(ArrayQueueADT.element(queue)==null && ArrayQueueADT.dequeue(queue)==null,"операции на пустой очереди");
        check(!ArrayQueueADT.enqueue(queue,null),"добавление null");

        for(int i=1;i<=5;i++){
            check(ArrayQueueADT.enqueue(queue,i),"добавление "+i);
        }

        check(!ArrayQueueADT.enqueue(queue,6) && ArrayQueueADT.size(queue)==5,"переполнение");
        check(Integer.valueOf(1).equals(ArrayQueueADT.element(queue)) && ArrayQueueADT.size(queue)==5,"первый элемент");
        check(Integer.valueOf(1).equals(ArrayQueueADT.dequeue(queue)),"удаление 1");
        check(Integer.valueOf(2).equals(ArrayQueueADT.dequeue(queue)),"удаление 2");

        check(ArrayQueueADT.enqueue(queue,6) && ArrayQueueADT.enqueue(queue,7),"циклическое добавление");

        ArrayQueueADT.enqueue(other,"другая");
        check(ArrayQueueADT.size(queue)==5 && "другая".equals(ArrayQueueADT.element(other)),"независимость экземпляров");

        for(int i=3;i<=7;i++){
            check(Integer.valueOf(i).equals(ArrayQueueADT.dequeue(queue)),"удаление "+i);
        }

        check(ArrayQueueADT.isEmpty(queue) && ArrayQueueADT.size(queue)==0,"очередь опустела");

        ArrayQueueADT.enqueue(queue,"строка");
        ArrayQueueADT.clear(queue);

        check(ArrayQueueADT.isEmpty(queue) && ArrayQueueADT.size(queue)==0 && ArrayQueueADT.size(other)==1,"очистка");
        check(ArrayQueueADT.enqueue(queue,"новый") && "новый".equals(ArrayQueueADT.dequeue(queue)),"работа после очистки");
    }

    private static void testArrayQueue(){
        ArrayQueue queue=new ArrayQueue();
        ArrayQueue other=new ArrayQueue();

        check(queue.isEmpty() && queue.size()==0,"пустая очередь");
        check(queue.element()==null && queue.dequeue()==null,"операции на пустой очереди");
        check(!queue.enqueue(null),"добавление null");

        for(int i=1;i<=5;i++){
            check(queue.enqueue(i),"добавление "+i);
        }

        check(!queue.enqueue(6) && queue.size()==5,"переполнение");
        check(Integer.valueOf(1).equals(queue.element()) && queue.size()==5,"первый элемент");
        check(Integer.valueOf(1).equals(queue.dequeue()),"удаление 1");
        check(Integer.valueOf(2).equals(queue.dequeue()),"удаление 2");

        check(queue.enqueue(6) && queue.enqueue(7),"циклическое добавление");

        other.enqueue("другая");
        check(queue.size()==5 && "другая".equals(other.element()),"независимость экземпляров");

        for(int i=3;i<=7;i++){
            check(Integer.valueOf(i).equals(queue.dequeue()),"удаление "+i);
        }

        check(queue.isEmpty() && queue.size()==0,"очередь опустела");

        queue.enqueue("строка");
        queue.clear();

        check(queue.isEmpty() && queue.size()==0 && other.size()==1,"очистка");
        check(queue.enqueue("новый") && "новый".equals(queue.dequeue()),"работа после очистки");
    }

    public static void main(String[] args){
        System.out.println("--- ArrayQueueModule ---");
        testModule();

        System.out.println("\n--- ArrayQueueADT ---");
        testADT();

        System.out.println("\n--- ArrayQueue ---");
        testArrayQueue();

        System.out.println("\nпройдено тестов: "+passed+" из "+total);
    }
}