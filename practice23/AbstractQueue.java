package practice23;

public abstract class AbstractQueue implements Queue {
    // инвариант-size>=0, size равно числу элементов очереди
    protected int size;

    @Override
    public boolean enqueue(Object element){
        if(element==null){
            System.out.println("нельзя добавить null");
            return false;
        }
        if(!enqueueImpl(element)){
            return false;
        }
        size++;
        return true;
    }

    @Override
    public Object element(){
        if(isEmpty()){
            System.out.println("очередь пуста");
            return null;
        }
        return elementImpl();
    }

    @Override
    public Object dequeue(){
        if(isEmpty()){
            System.out.println("очередь пуста");
            return null;
        }
        Object value=elementImpl();
        dequeueImpl();
        size--;
        return value;
    }

    @Override
    public int size(){
        return size;
    }

    @Override
    public boolean isEmpty(){
        return size==0;
    }

    @Override
    public void clear(){
        clearImpl();
        size=0;
    }

    protected abstract boolean enqueueImpl(Object element);
    protected abstract Object elementImpl();
    protected abstract void dequeueImpl();
    protected abstract void clearImpl();
}