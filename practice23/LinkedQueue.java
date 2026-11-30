package practice23;

public class LinkedQueue extends AbstractQueue {
    // инвариант-при size==0 head==null и tail==null
    // иначе от head до tail ровно size узлов, tail.next==null
    private Node head;
    private Node tail;

    private static class Node {
        private Object element;
        private Node next;

        public Node(Object element){
            this.element=element;
        }
    }

    @Override
    protected boolean enqueueImpl(Object element){
        Node node=new Node(element);
        if(isEmpty()){
            head=node;
        }else{
            tail.next=node;
        }
        tail=node;
        return true;
    }

    @Override
    protected Object elementImpl(){
        return head.element;
    }

    @Override
    protected void dequeueImpl(){
        head=head.next;
        if(head==null){
            tail=null;
        }
    }

    @Override
    protected void clearImpl(){
        head=null;
        tail=null;
    }
}