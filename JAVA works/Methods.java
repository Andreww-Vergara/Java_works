import java.util.Scanner;
public class Methods {
    static void intValidation(Scanner sc){
        while (!sc.hasNextInt()){
            System.out.println("<<Enter a correct value, please>>");
                sc.next();
        }}
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        int duguail=0;
        do{             
            System.out.println("Select an option:          ");
            System.out.println("1. Addition.......(press 1)");
            System.out.println("2. Subtraction....(press 2)");
            System.out.println("3. Multiplication.(press 3)");
            System.out.println("4. Division.......(press 4)");
            intValidation(sc);
            int choix = sc.nextInt(); 
                while(choix<1||choix>4){//range of valid options
                System.out.println(" <<Put a valid option, please>> ");
                intValidation(sc);
                choix = sc.nextInt();//repeat
                }
        System.out.println("Enter the first number: ");
            intValidation(sc);
            int num1 = sc.nextInt();
                while(num1==0){
                System.out.println("<<Don't use 0>>");
                intValidation(sc);
                num1 = sc.nextInt();
                }
        System.out.println("Enter the next number: ");
            intValidation(sc);
            int num2 = sc.nextInt();
                while(num2==0){
                System.out.println("<<Don't use 0>>");
                intValidation(sc);
                num2 = sc.nextInt();
                }
        int livx=0;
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
            break;  }
         System.out.println("The result is: " + num1);
        System.out.println("What's next?");
        System.out.println("1. Continue");
        System.out.println("2. Leave");    
            intValidation(sc);
            livx = sc.nextInt();
        while(livx==1){
            System.out.println("Select an option:          ");
            System.out.println("1. Addition.......(press 1)");
            System.out.println("2. Subtraction....(press 2)");
            System.out.println("3. Multiplication.(press 3)");
            System.out.println("4. Division.......(press 4)");
            intValidation(sc);
            int choix1 = sc.nextInt();
                while(choix1<1||choix1>4){//range of valid options
                System.out.println(" <<Put on a valid option, please>> ");
                intValidation(sc);
                choix1 = sc.nextInt();//repeat
                }
            System.out.println("Enter the next number: ");
            intValidation(sc);
            int numx = sc.nextInt();
                while(numx==0){
                System.out.println("<<Don't use 0>>");
                intValidation(sc);
                numx = sc.nextInt();
                }
            switch (choix1){
                case 1://addition
                num1 =num1+numx;
                break;
                case 2://subtraction
                num1 =num1-numx;                
                break;
                case 3://Multiplication
                num1 =num1*numx;
                break;
                case 4://division
                num1 =num1/numx;
                break;  }
            System.out.println("The result is: " + num1);
            System.out.println("What's next?");
            System.out.println("1. Continue");
            System.out.println("2. Leave"); 
            intValidation(sc);
            livx = sc.nextInt();
        }
                while(livx<1||livx>2){//range of valid options
                System.out.println(" <<Put on a valid option, please>> ");
                intValidation(sc);
                livx = sc.nextInt();//repeat
                }
        System.out.println("Sure you want to leave?");
        System.out.println("1. Back");
        System.out.println("2. Leave");   
            intValidation(sc);
            duguail = sc.nextInt();
}while (duguail<2);
        System.out.println("Bye.");
        }}