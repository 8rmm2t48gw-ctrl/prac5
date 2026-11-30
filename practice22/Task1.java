package practice22;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        RPNCalculator calculator=new RPNCalculator();

        System.out.println("--- RPN-калькулятор ---");
        System.out.println("пример выражения: 2 3 + 4 *");
        System.out.println("для выхода введите exit");

        while(true){
            System.out.print("введите выражение: ");
            if(!scanner.hasNextLine()) {
                break;
            }

            String expression=scanner.nextLine();
            if(expression.trim().equalsIgnoreCase("exit")){
                break;
            }
            Double result=calculator.calculate(expression);
            if(result!=null){
                System.out.println("результат: "+result);
            }
        }
        scanner.close();
    }
}