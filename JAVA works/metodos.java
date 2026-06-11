import java.util.Scanner;
public class metodos {
    static void intValidation(Scanner sc){
        while (!sc.hasNextInt()){
            System.out.println("<<Enter a correct value>>");
            sc.next();
        }}
        public static void main (String [] args){
        Scanner sc = new Scanner(System.in) ;
        int duguail;
        int duguailx;
        do{ do{
            System.out.println("Select an option:          ");
            System.out.println("1. Addition.......(press 1)");
            System.out.println("2. Subtraction....(press 2)");
            System.out.println("3. Multiplication.(press 3)");
            System.out.println("4. Division.......(press 4)");
            int choix = sc.nextInt();
        System.out.println("Enter the first number: ");
            intValidation(sc);
            int num1 = sc.nextInt();   
        System.out.println("Enter the next number: ");
            intValidation(sc);
            int num2 = sc.nextInt();
        switch (choix){
                case 1://addition
                num1 =num1+num2;
                break;
                case 2://subtraction
                num1 =num1-num2;                
                break;
                case 3://Multiplication
                num1 =num1*num2;
                break;
                case 4://division
                num1 =num1/num2;
                break;
            }System.out.println("The result is: " + num1);
        System.out.println("What's next?");
        System.out.println("1. Back to menu..(press 1)");
        System.out.println("2. Leave.........(press 2)");    
            intValidation(sc);
            duguail = sc.nextInt();
            }while (duguail<2);
        System.out.println("Sure you want to leave?");
        System.out.println("1. No.........(press 1)");
        System.out.println("2. yes........(press 2)");
            intValidation(sc);
            duguailx = sc.nextInt();
        }while(duguailx<2);
        System.out.println("Bye.");
        }}