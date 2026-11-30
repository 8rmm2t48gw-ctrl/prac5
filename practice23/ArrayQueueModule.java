package practice23;

public class ArrayQueueModule {
    // инвариант-0<=size<=elements.length 0<=head<elements.lengthМ, //
    // элементы очереди лежат по индексам (head+i)%elements.length 0<=i<size
    // элементы очереди не равны null, а остальные ячейки массива равны null
    private static Object[] elements=new Object[5];
    private static int head;
    private static int size;

    private ArrayQueueModule(){
    }

    // предусловие-element!=null и в очереди есть свободное место
    // постусловие-новый элемент находится в конце очереди, размер увеличен на 1, возврат true, порядок остальных не менялся.
    // при отказе очередь не меняется, возвращено false
    public static boolean enqueue(Object element){
        if(element==null){
            System.out.println("нельзя добавить null");
            return false;
        }
        if(size==elements.length){
            System.out.println("очередь заполнена");
            return false;
        }
        elements[(head+size)%elements.length]=element;
        size++;
        return true;
    }

    // предусловие-очередь не пуста, постусловие-возвращен первый элемент без удаления
    // если очередь пуста, возвращено null
    public static Object element(){
        if(isEmpty()){
            System.out.println("очередь пуста");
            return null;
        }
        return elements[head];
    }

    // предусловие-очередь не пуста, постусловие-первый элемент возвращен и удален
    // размер уменьшен на 1, если очередь пуста, возвращено null
    public static Object dequeue(){
        if(isEmpty()){
            System.out.println("очередь пуста");
            return null;
        }
        Object value=elements[head];
        elements[head]=null;
        head=(head+1)%elements.length;
        size--;
        return value;
    }

    // постусловие-возвращен размер, очередь не изменена
    public static int size(){
        return size;
    }

    // постусловие-возвращено size==0, очередь не изменена
    public static boolean isEmpty(){
        return size==0;
    }

    // постусловие=очередь пуста, размер равен 0
    public static void clear(){
        for(int i=0;i<elements.length;i++){
            elements[i]=null;
        }
        head=0;
        size=0;
    }
}