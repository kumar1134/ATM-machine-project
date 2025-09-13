package atmmachine;

import java.util.Scanner;

class ATMMchine{
    float balance =  10000;
    int pin=0000;
    public void checkpin(){
        System.out.println("enter your pin: ");
        Scanner sc = new Scanner(System.in);
        int enteredpin = sc.nextInt();
        if(enteredpin==pin){
      menu();
        }
        else{
            System.out.println("incorrect pin");
        }
    }
    public void checkbalance(){
        System.out.println("your balance is: "+balance);
        menu();
    }
    public void withdraw(){
        System.out.println("enter the amount to withdraw: ");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        if(amount>balance){
            System.out.println("insufficient balance");
        }
        else{
            balance-=amount;
            System.out.println("withdraw successful");
        }
        menu();
    }
    public void deposit(){
        System.out.println("enter amount to deposit: ");
        Scanner sc= new Scanner(System.in);
        float deposit = sc.nextFloat();
        balance+=deposit;
        System.out.println("deposit successful");
        menu();
    }
    public void menu(){
        System.out.println("1. check balance\n2. withdraw\n3. deposit\n4. exit");
        System.out.println("enter your choice: ");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        switch(choice){
            case 1:
               checkbalance();
                break;
            case 2:
                withdraw();
                System.out.println("enter amount to withdraw: ");
                float amount = sc.nextFloat();
                if(amount>balance){
                    System.out.println("insufficient balance");
                }
                else{
                    balance-=amount;
                    System.out.println("withdraw successful");
                }
                break;
            case 3:
                deposit();
                break;
            case 4:
                System.out.println("exit");
                System.exit(0);
                break;

            default:
                System.out.println("invalid choice");
        }
        }
    }

public class ATM {
    public static void main(String[] args) {
ATMMchine obj = new ATMMchine();
obj.checkpin();
    }

}
