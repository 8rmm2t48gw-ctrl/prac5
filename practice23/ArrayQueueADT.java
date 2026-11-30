package practice23;

public class ArrayQueueADT {
    // инвариант-0<=size<=elements.length, 0<=head<elements.length
    // элементы очереди лежат по индексам (head+i)%elements.length, 0<=i<size
    // элементы очереди не равны null, остальные ячейки равны null
    // для всех методов queue!=null
    private Object[] elements=new Object[5];
    private int head;
    private int size;

    // предусловие-element!=null и очередь не заполнена
    // постусловие-элемент добавлен в конец, размер увеличен на 1, возвращено true
    // при отказе очередь не меняется, возвращено false
    public static boolean enqueue(ArrayQueueADT queue,Object element) {
        if (element==null) {
            System.out.println("нельзя добавить null");
            return false;
        }
        if (queue.size==queue.elements.length) {
            System.out.println("очередь заполнена");
            return false;
        }
        queue.elements[(queue.head+queue.size) % queue.elements.length]=element;
        queue.size++;
        return true;
    }

    // предусловие-очередь не пуста, постусловие-возвращен первый элемент без удаления
    // если очередь пуста, возвращено null.
    public static Object element(ArrayQueueADT queue){
        if(isEmpty(queue)){
            System.out.println("очередь пуста");
            return null;
        }
        return queue.elements[queue.head];
    }

    // предусловие-очередь не пуста, постусловие-первый элемент возвращен и удален
    // размер уменьшен на 1, если очередь пуста, возвращено null
    public static Object dequeue(ArrayQueueADT queue){
        if(isEmpty(queue)){
            System.out.println("очередь пуста");
            return null;
        }
        Object value=queue.elements[queue.head];
        queue.elements[queue.head]=null;
        queue.head=(queue.head+1)%queue.elements.length;
        queue.size--;
        return value;
    }

    // постуссловие-возвращен размер, очередь не изменена
    public static int size(ArrayQueueADT queue){
        return queue.size;
    }

    // постусловие-возвращено size==0, очередь не изменена
    public static boolean isEmpty(ArrayQueueADT queue){
        return queue.size==0;
    }

    // постусловие-очередь пуста, размер равен 0
    public static void clear(ArrayQueueADT queue){
        for(int i=0;i<queue.elements.length;i++){
            queue.elements[i]=null;
        }
        queue.head=0;
        queue.size=0;
    }
}