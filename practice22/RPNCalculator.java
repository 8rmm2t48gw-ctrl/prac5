package practice22;

public class RPNCalculator {
    public Double calculate(String expression){
        if(expression==null || expression.trim().isEmpty()){
            System.out.println("выражение не должно быть пустым");
            return null;
        }

        expression=expression.trim();
        String[] parts=expression.split("\\s+");

        Stack stack=new Stack(parts.length);

        for(String part:parts){
            if(isOperation(part)){
                Double b=stack.pop();
                if(b==null){
                    return null;
                }

                Double a=stack.pop();
                if(a==null){
                    return null;
                }

                Double result=calculateOperation(a,b,part);
                if(result==null){
                    return null;
                }

                stack.push(result);
            }else{
                if(!part.matches("[+-]?[0-9]+(\\.[0-9]+)?")){
                    System.out.println("недопустимый элемент: "+part);
                    return null;
                }

                double number=Double.parseDouble(part);
                if(!Double.isFinite(number)){
                    System.out.println("слишком большое число");
                    return null;
                }

                stack.push(number);
            }
        }

        if(stack.getSize()!=1){
            System.out.println("в выражении остались лишние операнды");
            return null;
        }

        return stack.pop();
    }

    private boolean isOperation(String part){
        return part.equals("+") || part.equals("-") || part.equals("*") || part.equals("/");
    }

    private Double calculateOperation(double a,double b,String operation){
        double result;

        switch(operation){
            case "+":
                result=a+b;
                break;
            case "-":
                result=a-b;
                break;
            case "*":
                result=a*b;
                break;
            case "/":
                if(b==0){
                    System.out.println("деление на ноль");
                    return null;
                }
                result=a/b;
                break;
            default:
                return null;
        }

        if(!Double.isFinite(result)){
            System.out.println("переполнение при вычислении");
            return null;
        }

        return result;
    }
}