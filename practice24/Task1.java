package practice24;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args){
        ComplexAbstractFactory factory=new ConcreteFactory();
        System.out.println("число без параметров: "+factory.createComplex());

        Scanner scanner=new Scanner(System.in);
        System.out.print("введите действительную часть: ");
        if(!scanner.hasNextInt()){
            System.out.println("ошибка: необходимо целое число");
            scanner.close();
            return;
        }
        int real=scanner.nextInt();

        System.out.print("введите мнимую часть: ");
        if(!scanner.hasNextInt()){
            System.out.println("ошибка: необходимо целое число");
            scanner.close();
            return;
        }
        int image=scanner.nextInt();

        System.out.println("число: "+factory.CreateComplex(real,image));
        scanner.close();
    }
}