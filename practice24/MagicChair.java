package practice24;

public class MagicChair implements Chair {
    public void doMagic(){
        System.out.println("магический стул выполняет магию");
    }

    @Override
    public String toString(){
        return "магический стул";
    }
}