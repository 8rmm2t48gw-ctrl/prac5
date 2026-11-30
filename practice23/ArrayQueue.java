package practice23;

public class ArrayQueue extends AbstractQueue {
    // инвариант-0<=size<=elements.length, 0<=head<elements.length
    // элементы очереди лежат по индексам (head+i)%elements.length, 0<=i<size, все остальные ячейки равны null
    private Object[] elements=new Object[5];
    private int head;

    @Override
    protected boolean enqueueImpl(Object element){
        if(size==elements.length){
            System.out.println("очередь заполнена");
            return false;
        }
        elements[(head+size)%elements.length]=element;
        return true;
    }

    @Override
    protected Object elementImpl(){
        return elements[head];
    }

    @Override
    protected void dequeueImpl(){
        elements[head]=null;
        head=(head+1)%elements.length;
    }

    @Override
    protected void clearImpl(){
        for(int i=0;i<elements.length;i++){
            elements[i]=null;
        }
        head=0;
    }
}