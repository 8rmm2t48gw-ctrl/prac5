package practice22;

public class Stack {
    private double[] elements;
    private int top;
    public Stack(int capacity){
        if(capacity<=0){
            System.out.println("некорректный размер стека");
            capacity=0;
        }
        elements=new double[capacity];
        top=-1;
    }

    public boolean push(double value){
        if(isFull()){
            System.out.println("переполнение стека");
            return false;
        }
        top++;
        elements[top]=value;
        return true;
    }

    public Double pop(){
        if(isEmpty()){
            System.out.println("Невозможно выполнить POP для пустого стека");
            return null;
        }
        double value=elements[top];
        top--;
        return value;
    }

    public Double peek(){
        if(isEmpty()){
            System.out.println("стек пуст");
            return null;
        }
        return elements[top];
    }

    public int getSize(){
        return top+1;
    }

    public boolean isEmpty(){
        return top==-1;
    }

    public boolean isFull(){
        return top==elements.length-1;
    }
}