package mis.javafxcalculator;

public class Calculator {

    private double num1;
    private double num2;

    public void setNumbers(double a, double b) {
        num1 = a;
        num2 = b;
    }

    public double add() {
        return num1 + num2;
    }

    public double subtract() {
        return num1 - num2;
    }
    
    public double multiply(){
        return num1 * num2;
    }
    
    public double divide(){
        if(num2==0){
            throw new ArithmeticException("不能除以 0");
        }else{
            return num1/num2;
        }
    }
    
    //
    
    public static void main(String[] args) {

    Calculator c = new Calculator();

    c.setNumbers(12, 4);

    System.out.println("加法：" + c.add());
    System.out.println("減法：" + c.subtract());
    System.out.println("乘法：" + c.multiply());
    System.out.println("除法：" + c.divide());

}
    
}
