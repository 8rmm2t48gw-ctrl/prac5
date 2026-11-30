package practice24;

public class Task2 {
    public static void main(String[] args){
        AbstractChairFactory factory=new ChairFactory();
        Client client=new Client();

        VictorianChair victorian=factory.createVictorianChair();
        client.setChair(victorian);
        client.sit();
        System.out.println("возраст стула: "+victorian.getAge());

        MagicChair magic=factory.createMagicanChair();
        client.Sit(magic);
        magic.doMagic();

        FunctionalChair functional=factory.createFunctionalChair();
        client.Sit(functional);
        System.out.println("сумма: "+functional.sum(5,3));
    }
}
