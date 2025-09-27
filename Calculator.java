import java.util.Scanner;

public class Calculator {
    
    // 加法方法
    public static double add(double a, double b) {
        return a + b;
    }
    
    // 减法方法
    public static double subtract(double a, double b) {
        return a - b;
    }
    
    // 乘法方法
    public static double multiply(double a, double b) {
        return a * b;
    }
    
    // 除法方法
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("错误：除数不能为零");
        }
        return a / b;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("简易命令行计算器");
        System.out.println("支持的操作: + (加), - (减), * (乘), / (除)");
        System.out.println("请输入表达式 (例如: 5 + 3):");
        
        try {
            // 读取输入
            String input = scanner.nextLine();
            
            // 分割输入
            String[] parts = input.split(" ");
            
            // 检查输入格式
            if (parts.length != 3) {
                System.out.println("输入格式错误，请使用: 数字 操作符 数字 (例如: 5 + 3)");
                return;
            }
            
            // 解析数字
            double num1 = Double.parseDouble(parts[0]);
            double num2 = Double.parseDouble(parts[2]);
            
            // 解析操作符并执行相应运算
            String operator = parts[1];
            double result;
            
            switch (operator) {
                case "+":
                    result = add(num1, num2);
                    System.out.println("结果: " + result);
                    break;
                case "-":
                    result = subtract(num1, num2);
                    System.out.println("结果: " + result);
                    break;
                case "*":
                    result = multiply(num1, num2);
                    System.out.println("结果: " + result);
                    break;
                case "/":
                    try {
                        result = divide(num1, num2);
                        System.out.println("结果: " + result);
                    } catch (ArithmeticException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                default:
                    System.out.println("不支持的操作符: " + operator);
                    System.out.println("请使用: +, -, *, 或 /");
            }
        } catch (NumberFormatException e) {
            System.out.println("输入错误: 请输入有效的数字");
        } finally {
            scanner.close();
        }
    }
}