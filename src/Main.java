//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the name:");
        String name=sc.next();
        System.out.println("enter the age:");
        int age=sc.nextInt();
        System.out.println("enter the gender:");
        String gender=sc.next();
        System.out.println("enter the account balanced");
        int balanced=sc.nextInt();
        System.out.println("enter the phone number ");
        int number=sc.nextInt();
        System.out.println("enter the option");
        String menu=sc.next();
        switch (menu)
        {
            case "loan":
                System.out.println("enter the loan amount");
                int amount=sc.nextInt();
                System.out.println("enter the time");
                double t=sc.nextDouble();
                double r=9.1;
                double interest=(amount*r*t)/100;
                System.out.println("the rate of interest"+interest);
                break;
            case "withdrawn":
                System.out.println("enter the amount to drawn:");
                int withdrawn=sc.nextInt();
                int updatebalanced=balanced-withdrawn;
                balanced=updatebalanced;
                if (balanced>0) {
                    System.out.println(balanced);
                }
                else {
                    System.out.print("insufficent");
                }
                break;
            case "deposite":
                System.out.println("enter the deposite amount:");
                int despoiste=sc.nextInt();
                double depositeamount=balanced+despoiste;
                System.out.println(depositeamount);
                break;
            case "account":
                System.out.println(balanced);
                System.out.println(name);
                System.out.println(age);
                System.out.println(number);
                break;
            default:
                System.out.println("enter the vaild menu!!");

        }}}