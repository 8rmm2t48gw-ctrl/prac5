package practice22;

public class Task2 {
    private static int passed=0;
    private static int total=0;

    private static void check(boolean condition,String name){
        total++;
        if(condition){
            passed++;
            System.out.println(name+": тест пройден");
        }else{
            System.out.println(name+": тест не пройден");
        }
    }

    private static void testResult(RPNCalculator calculator,String expression,double expected){
        Double result=calculator.calculate(expression);
        check(result!=null && Math.abs(result-expected)<0.000000001,expression);
    }

    private static void testError(RPNCalculator calculator,String expression){
        Double result=calculator.calculate(expression);
        check(result==null,"ошибочное выражение ["+expression+"]");
    }

    private static void testStack(){
        Stack stack=new Stack(2);
        check(stack.isEmpty() && stack.getSize()==0,"новый стек");
        stack.push(10);
        stack.push(20);

        check(stack.isFull() && stack.getSize()==2,"заполнение стека");
        Double value=stack.peek();
        check(value!=null && value==20 && stack.getSize()==2,"просмотр вершины");

        check(!stack.push(30) && stack.getSize()==2,"переполнение стека");

        value=stack.pop();
        check(value!=null && value==20 && stack.getSize()==1,"извлечение последнего элемента");

        value=stack.pop();
        check(value!=null && value==10 && stack.isEmpty(),"извлечение первого элемента");

        check(stack.pop()==null && stack.isEmpty() && stack.getSize()==0,"POP пустого стека");

        check(stack.peek()==null && stack.isEmpty(),"PEEK пустого стека");

        stack.push(40);
        value=stack.pop();
        check(value!=null && value==40 && stack.isEmpty(),"работа после ошибки");

        Stack emptyStack=new Stack(0);
        check(!emptyStack.push(10) && emptyStack.isEmpty(),"некорректная емкость стека");
    }

    public static void main(String[] args){
        RPNCalculator calculator=new RPNCalculator();

        System.out.println("--- тестирование калькулятора ---");

        testResult(calculator,"2 3 +",5);
        testResult(calculator,"8 5 -",3);
        testResult(calculator,"2 3 *",6);
        testResult(calculator,"5 2 /",2.5);
        testResult(calculator,"2 3 + 4 *",20);
        testResult(calculator,"2 8 -",-6);
        testResult(calculator,"2 3 * 4 5 * +",26);
        testResult(calculator,"2 3 4 5 6 * + - /",-2.0/31);
        testResult(calculator,"12 3 +",15);
        testResult(calculator,"-3 2.5 *",-7.5);
        testResult(calculator,"  2   3 +  ",5);
        testResult(calculator,"42",42);
        testResult(calculator,"5 5 -",0);

        testError(calculator,"1 2 + *");
        testError(calculator,"+");
        testError(calculator,"5 0 /");
        testError(calculator,"1 2 3 +");
        testError(calculator,"2 a +");
        testError(calculator,"2 + 3");
        testError(calculator,"");
        testError(calculator,null);

        testResult(calculator,"8 2 /",4);

        System.out.println();
        System.out.println("--- тестирование стека ---");

        testStack();

        System.out.println();
        System.out.println("пройдено тестов: "+passed+" из "+total);
        System.out.println("не пройдено тестов: "+(total-passed));
    }
}