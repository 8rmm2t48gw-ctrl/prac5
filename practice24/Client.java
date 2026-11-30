package practice24;

public class Client {
    public Chair chair;

    public void setChair(Chair chair){
        this.chair=chair;
    }

    public void sit(){
        if(chair==null){
            System.out.println("стул не выбран");
            return;
        }
        System.out.println("клиент использует стул: "+chair);
    }

    public void Sit(Chair chair){
        setChair(chair);
        sit();
    }
}