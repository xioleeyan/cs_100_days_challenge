package the_basics;

public class Operators {
    static void main() {
        int a = 5;
        int b = 3;
        int sum = a + b;
        int sub = a - b;
        int mul = a * b;
        int div = a / b;
        int mod = a % b;

        System.out.println(sum);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
        System.out.println(mod);

        int multiCalculation = 3 * 4 - 8 / 2 + 15 % 4;
        int multiCalculation2 = (3 * 4 - 8) / 2 + 15 % 4;

        System.out.println(multiCalculation);
        System.out.println(multiCalculation2);

        System.out.println("--------------------");

        int c = 5;

        boolean comResult1 = a < b;
        boolean comResult2 = a > b;
        boolean comResult3 = a >= c;
        boolean comResult4 = a <= b;
        boolean comResult5 = a == b;
        boolean comResult6 = a != b;

        System.out.println(comResult1);
        System.out.println(comResult2);
        System.out.println(comResult3);
        System.out.println(comResult4);
        System.out.println(comResult5);
        System.out.println(comResult6);

        System.out.println("--------------------");

        boolean logicalResult1 = a > b && a < b;
        boolean logicalResult2 = a > b || a < b;

        System.out.println(logicalResult1);
        System.out.println(logicalResult2);

        System.out.println("--------------------");

        boolean preResult = a + b > b + c && b * c < a / b;

        System.out.println(preResult);





    }
}

//Operators
//Operators Precedence

//Arithmetic Operators => * / % + -
//Relational Operators (or) Comparison => > < >= <= == !=
//Logical Operators => && || !
//Assignment Operator =