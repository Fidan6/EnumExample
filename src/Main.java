//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String num1 ="25";
        String num2 ="10";

        System.out.println("num1:"+num1);
        System.out.println("num2:"+num2);

        int a =Integer.parseInt(num1);
        int b=Integer.parseInt(num2);

        int sum= a+b;
        System.out.println(sum);

        String sumString=Integer.toString(sum);
        System.out.println(sumString);

    }
}