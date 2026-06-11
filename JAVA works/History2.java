import java.util.Scanner;
import java.util.Vector;
    public class History2 {
        static void doubleV(Scanner sc){
            while(!sc.hasNextDouble()){
                System.out.println("<<Correct value, please>>");
                sc.next();
            }}
        static void intV(Scanner sc){
            while(!sc.hasNextInt()){
                System.out.println("<<Correct value, please>>");
                sc.next();
            }}
        static void longV(Scanner sc){
            while(!sc.hasNextLong()){
                System.out.println("<<Correct value, please>>");
                sc.next();
            }}
    static class Sum{
        double value1;
        double value2;
        double value3;
        double value4;
        double value5;
        double value6;
        Sum(double sum1, double sum2, double sum3, double sum4, double sum5, double rsum){
            value1 = sum1;
            value2 = sum2;
            value3 = sum3;
            value4 = sum4;
            value5 = sum5;
            value6 = rsum;
        }}
    static class Sub{
        double value1;
        double value2;
        double value3;
        double value4;
        double value5;
        double value6;
        Sub(double sub1, double sub2, double sub3, double sub4, double sub5, double rsub){
            value1 = sub1;
            value2 = sub2;
            value3 = sub3;
            value4 = sub4;
            value5 = sub5;
            value6 = rsub;
        }}

    static class Mul{
        double value1;
        double value2;
        double value3;
        double value4;
        double value5;
        double value6;
        Mul(double mul1, double mul2, double mul3, double mul4, double mul5, double rmul){
            value1 = mul1;
            value2 = mul2;
            value3 = mul3;
            value4 = mul4;
            value5 = mul5;
            value6 = rmul;
        }}
        
    static class Div{
        double value1;
        double value2;
        double value3;
        double value4;
        Div(double div1, double div2, double div3, double rdiv){
            value1 = div1;
            value2 = div2;
            value3 = div3;
            value4 = rdiv;
        }}
    static class Fac{
        int value1;
        long value2;
        Fac(int fac, Long rfac){
            value1 = fac;
            value2 = rfac;
        }}

public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    Vector<Sum> listsum = new Vector<>();
    Vector<Sub> listsub = new Vector<>();
    Vector<Mul> listmul = new Vector<>();
    Vector<Div> listdiv = new Vector<>();
    Vector<Fac> listfac = new Vector<>();
        int fuga=0;    
    do{
        System.out.println(".-----------------------------.");
        System.out.println("|  Welcome to the Calculator  |");
        System.out.println("| Select an option:           |");
        System.out.println("| 1. Addition.......(press 1) |");
        System.out.println("| 2. Subtraction....(press 2) |");
        System.out.println("| 3. Multiplication.(press 3) |");
        System.out.println("| 4. Division.......(press 4) |");
        System.out.println("| 5. Factorial......(press 5) |");
        System.out.println("| 6. History........(press 6) |");
        System.out.println("| 7. Leave..........(press 7) |");
        System.out.println("°-----------------------------°");
            intV(sc);
        int Mainm = sc.nextInt();
            switch(Mainm){
        case 1:
            int exitsum = 0;
            do{
                System.out.println(".-------------------------.");
                System.out.println("| ADDITION MENU           |");
                System.out.println("| What do you want to do? |");
                System.out.println("| 1. Addition...(press 1) |");
                System.out.println("| 2. History....(press 2) |");
                System.out.println("| 3. Leave......(press 3) |");
                intV(sc);
                int MMsum = sc.nextInt();
                switch(MMsum){
                    case 1:
                System.out.println("| Put the amount of times |");
                System.out.println("| you want to add:        |");
                    intV(sc);
                int CCsum = sc.nextInt();
                System.out.println(".---------------------------.");
                System.out.println("|>You need to put 5 numbers<|");
                System.out.println("| If you don't want 5, then |");
                System.out.println("| Put 0 instead:            |");
                    for(int i=0; i < CCsum; i++){
                        System.out.println("| Enter the first number to add: |");
                        doubleV(sc);
                        Double sum1 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the next number to add: |");
                        doubleV(sc);
                        Double sum2 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the next number to add: |");
                        doubleV(sc);
                        Double sum3 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the next number to add: |");
                        doubleV(sc);
                        Double sum4 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the last number to add: |");
                        doubleV(sc);
                        Double sum5 = sc.nextDouble();
                        sc.nextLine();
                        double rsum = sum1 + sum2 + sum3 + sum4 + sum5;
                            listsum.add(new Sum(sum1, sum2, sum3, sum4, sum5, rsum));
                            System.out.println("\n.-------------------.");
                            System.out.println("| The result of the   |");
                            System.out.println("| operation "+(i+1)+" is: "+rsum+"\n");
                            System.out.println(".------------.");
                            System.out.println("| Continue: (Press ENTER) |");
                            sc.nextLine();
                        }
                    System.out.println("\n| What is next?                   |");
                    System.out.println("| 1. Back to add menu...(Press 1) |");
                    System.out.println("| 2. Leave..............(Press 2) |");
                    intV(sc);
                    exitsum = sc.nextInt();
                break;
                case 2:
                int nsum = 0;
                for(Sum add : listsum){
                    nsum++;
                    System.out.println("\n| Addition No. "+ nsum);
                    System.out.println("| "+add.value1+" + "+add.value2+" + "+add.value3+" + "+add.value4+" + "+add.value5+" = "+add.value6 );
                }
                if (nsum<1){
                    System.out.println("<<No operations registered yet>>");
                }
                System.out.println("| Continue: (Press ENTER) |");
                sc.nextLine();
                sc.nextLine();
                break;
                case 3:
                exitsum=3;
                break;
                default:
                System.out.println("<<Enter a correct option>>");
                intV(sc);
                MMsum=sc.nextInt();
                break;
                    }    
            }while(exitsum < 3);
        break;
        case 2:
        int exitsub = 0;
            do{
                System.out.println(".-------------------------.");
                System.out.println("| SUBTRACTION MENU        |");
                System.out.println("| What do you want to do? |");
                System.out.println("| 1. Subtract...(press 1) |");
                System.out.println("| 2. History....(press 2) |");
                System.out.println("| 3. Leave......(press 3) |");
                intV(sc);
                int MMsub = sc.nextInt();
                switch(MMsub){
                    case 1:
                System.out.println("| Put the amount of times |");
                System.out.println("| you want to subtract:   |");
                    intV(sc);
                int CCsub = sc.nextInt();
                System.out.println(".---------------------------.");
                System.out.println("|>You need to put 5 numbers<|");
                System.out.println("| If you don't want 5, then |");
                System.out.println("| Put 0 instead:            |");
                    for(int i=0; i < CCsub; i++){
                        System.out.println("| Enter the number to be subtracted: |");
                        doubleV(sc);
                        Double sub1 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the first number to subtract: |");
                        doubleV(sc);
                        Double sub2 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the next number to subtract: |");
                        doubleV(sc);
                        Double sub3 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the next number to subtract: |");
                        doubleV(sc);
                        Double sub4 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the last number to subtract: |");
                        doubleV(sc);
                        Double sub5 = sc.nextDouble();
                        sc.nextLine();
                        double rsub = sub1-sub2-sub3-sub4-sub5;
                            listsub.add(new Sub(sub1, sub2, sub3, sub4, sub5, rsub));
                            System.out.println("\n.-------------------.");
                            System.out.println("| The result of the   |");
                            System.out.println("| operation "+(i+1)+" is: "+rsub+"\n");
                            System.out.println(".------------.");
                            System.out.println("| Continue: (Press ENTER) |");
                            sc.nextLine();
                        }
                        System.out.println("\n| What is next?                           |");
                        System.out.println("| 1. Back to subtraction menu...(Press 1) |");
                        System.out.println("| 2. Leave......................(Press 2) |");
                    intV(sc);
                    exitsub = sc.nextInt();
                    break;
                    case 2:
                    int nsub =0;
                    for(Sub res : listsub){
                        nsub++;
                        System.out.println("\n| Subtraction No. "+ nsub);
                        System.out.println("| "+res.value1+" - "+res.value2+" - "+res.value3+" - "+res.value4+" - "+res.value5+" = "+res.value6 );
                    }
                    if (nsub<1){
                        System.out.println("<<No operations registered yet>>");
                    }
                    System.out.println("| Continue: (Press ENTER) |");
                    sc.nextLine();
                    sc.nextLine();
                    break;
                    case 3:
                    exitsub = 3;
                    break;
                    default:
                System.out.println("<<Enter a correct option>>");
                intV(sc);
                MMsub=sc.nextInt();
                break;
                }
            }while(exitsub < 3);
        break;
        case 3:
        int exitmul = 0;
            do{
                System.out.println(".-------------------------.");
                System.out.println("|   MULTIPLICATION MENU   |");
                System.out.println("| What do you want to do? |");
                System.out.println("| 1. Multiply...(press 1) |");
                System.out.println("| 2. History....(press 2) |");
                System.out.println("| 3. Leave......(press 3) |");
                intV(sc);
                int MMmul = sc.nextInt();
                switch(MMmul){
                    case 1:
                System.out.println(".-------------------------.");
                System.out.println("| Put the amount of times  |");
                System.out.println("| you want to multiply:    |");
                    intV(sc);
                int CCmul = sc.nextInt();
                System.out.println(".---------------------------.");
                System.out.println("|>You need to put 5 numbers<|");
                System.out.println("| If you don't want 5, then |");
                System.out.println("| Put 1 instead:            |");
                    for(int i=0; i < CCmul; i++){
                        System.out.println("| Enter the first number to multiply: |");
                        doubleV(sc);
                        Double mul1 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the next number to multiply: |");
                        doubleV(sc);
                        Double mul2 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the next number to multiply: |");
                        doubleV(sc);
                        Double mul3 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the next number to multiply: |");
                        doubleV(sc);
                        Double mul4 = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("| Enter the last number to multiply: |");
                        doubleV(sc);
                        Double mul5 = sc.nextDouble();
                        sc.nextLine();
                        double rmul = mul1*mul2*mul3*mul4*mul5;
                            listmul.add(new Mul(mul1, mul2, mul3, mul4, mul5, rmul));
                            System.out.println("\n.-------------------.");
                            System.out.println("| The result of the   |");
                            System.out.println("| operation "+(i+1)+" is: "+rmul+"\n");
                            System.out.println(".------------.");
                            System.out.println("| Continue: (Press ENTER) |");
                            sc.nextLine();
                        }
                    System.out.println("\n| What is next?                        |");
                    System.out.println("| 1. Back to multiply menu...(Press 1) |");
                    System.out.println("| 2. Leave...................(Press 2) |");
                    intV(sc);
                    exitmul = sc.nextInt();
                break;
                case 2:
                    int nmul=0;
                for(Mul mul : listmul){
                    nmul++;
                System.out.println("\n| Multiplication No. "+ nmul);
                System.out.println("| "+mul.value1+" * "+mul.value2+" * "+mul.value3+" * "+mul.value4+" * "+mul.value5+" = "+mul.value6 );
            }
            if (nmul<1){
                System.out.println("<<No operations registered yet>>");
            }
            System.out.println("| Continue: (Press ENTER) |");
            sc.nextLine();
            sc.nextLine();
            break;
            case 3:
            exitmul=3;
            break;
            default:
            System.out.println("<<Enter a correct option>>");
            intV(sc);
            MMmul=sc.nextInt();
            break;
                    }
                }while(exitmul < 2);
        break;
        case 4:
        int exitdiv = 0;
            do{
                System.out.println(".-------------------------.");
                System.out.println("| DIVISION MENU           |");
                System.out.println("| What do you want to do? |");
                System.out.println("| 1. division...(Press 1) |");
                System.out.println("| 2. History....(Press 2) |");
                System.out.println("| 3. Leave......(Press 3) |");
                    intV(sc);
                    int MMdiv = sc.nextInt();
                    switch(MMdiv){
                        case 1:
                    System.out.println("| Put the amount of times |");
                    System.out.println("| you want to divide:     |");
                        intV(sc);
                int CCdiv = sc.nextInt();
                System.out.println(".---------------------------.");
                System.out.println("|>You need to put 3 numbers<|");
                System.out.println("| If you don't want 3, then |");
                System.out.println("| Put 1 instead:            |");
                    for(int i=0; i < CCdiv; i++){
                        System.out.println("| Enter the number to be divided: |");
                        doubleV(sc);
                        Double div1 = sc.nextDouble();
                        sc.nextLine();
                        while(div1==0){
                            System.out.println("<<Can't divide with 0>>");
                            div1 = sc.nextDouble();
                        }
                        System.out.println("| Enter the next number to divide: |");
                        doubleV(sc);
                        Double div2 = sc.nextDouble();
                        sc.nextLine();
                        while(div2==0){
                            System.out.println("<<Can't divide with 0>>");
                            div2 = sc.nextDouble();
                        }
                        System.out.println("| Enter the last number to divide: |");
                        doubleV(sc);
                        Double div3 = sc.nextDouble();
                        sc.nextLine();
                        while(div3==0){
                            System.out.println("<<Can't divide with 0>>");
                            div3 = sc.nextDouble();
                        }
                        double rdiv = ( div1 / div2 / div3);
                            listdiv.add(new Div(div1, div2, div3, rdiv));
                            System.out.println("\n.-------------------.");
                            System.out.println("| The result of the   |");
                            System.out.println("| operation "+(i+1)+" is: "+rdiv+"\n");
                            System.out.println(".------------.");
                            System.out.println("| Continue: (Press ENTER) |");
                            sc.nextLine();
                        }
                    System.out.println("\n| What is next?                        |");
                    System.out.println("| 1. Back to division menu...(Press 1) |");
                    System.out.println("| 2. Leave...................(Press 2) |");
                    intV(sc);
                    exitdiv = sc.nextInt();
                        break;
                        case 2:
                           int ndiv = 0;
                        for(Div div : listdiv){
                            ndiv++;
                            System.out.println("\n| Division No. "+ ndiv);
                            System.out.println("| "+div.value1+" / "+div.value2+" / "+div.value3+" = "+div.value4 );
                        }
                        if (ndiv<1){
                            System.out.println("<<No operations registered yet>>");
                        }
                        System.out.println("| Continue: (Press ENTER) |");
                        sc.nextLine();
                        sc.nextLine();
                        break;
                        case 3:
                        exitdiv=3;
                        break;
                        default:
                        System.out.println("<<Enter a correct option>>");
                        intV(sc);
                        MMdiv=sc.nextInt();
                        break;
                    }
            }while(exitdiv < 2);
        break;
        case 5:
        int exitfac=0;
        do{
        System.out.println("| FACTORIAL MENU           |");
        System.out.println("| What do you want to do?  |");
        System.out.println("| 1. Factorial...(Press 1) |");
        System.out.println("| 2. History.....(Press 2) |");
        System.out.println("| 3. Leave.......(Press 3) |");
            intV(sc);
        int MMfac = sc.nextInt();
        switch(MMfac){
            case 1:
        System.out.println("| Put the number to do the    |");
        System.out.println("| factorial:                  |");
            intV(sc);
            int fac = sc.nextInt();
            long rfac=1;
            for (int in=1; in<=fac; in++){
                rfac=in*rfac;
            }
            listfac.add(new Fac(fac, rfac));
            System.out.println("\n.-------------.");
            System.out.println("| The result of |");
            System.out.println("| "+fac+"! is: "+ rfac+"\n");
            System.out.println("| Continue: (Press ENTER) |");
                sc.nextLine();
            System.out.println("| Keep in factorial?   |");
            System.out.println("| 1. Keep....(Press 1) |");
            System.out.println("| 2. Leave...(Press 2) |");
            intV(sc);
            exitfac = sc.nextInt();
            break;
            case 2:
            int nfac = 0;
            for(Fac fact : listfac){
                nfac++;
                System.out.println("\n| Factorial No. "+ nfac);
                System.out.println("| "+fact.value1+" ! = "+fact.value2);
            }
            if (nfac<1){
                System.out.println("<<No operations registered yet>>");
            }
            System.out.println("| Continue: (Press ENTER) |");
            sc.nextLine();
            sc.nextLine();
            break;
            case 3:
            exitfac=3;
            break;
            default:
            System.out.println("<<Enter a correct option>>");
            intV(sc);
            MMfac=sc.nextInt();
            break;
        }
    }while(exitfac<2);
        break;
        case 6:
        int vacio = 0;
            for(Sum add : listsum){
                vacio++;
                System.out.println("\n| Addition No. "+ vacio);
                System.out.println("| "+add.value1+"+"+add.value2+"+"+add.value3+"+"+add.value4+"+"+add.value5+"="+add.value6 );
            }for(Sub res : listsub){
                vacio++;
                System.out.println("\n| Subtraction No. "+ vacio);
                System.out.println("| "+res.value1+"-"+res.value2+"-"+res.value3+"-"+res.value4+"-"+res.value5+"="+res.value6 );
            }for(Mul mul : listmul){
                vacio++;
                System.out.println("\n| Multiplication No. "+ vacio);
                System.out.println("| "+mul.value1+"*"+mul.value2+"*"+mul.value3+"*"+mul.value4+"*"+mul.value5+"="+mul.value6 );
            }for(Div div : listdiv){
                vacio++;
                System.out.println("\n| Division No. "+ vacio);
                System.out.println("| "+div.value1+"/"+div.value2+"/"+div.value3+"="+div.value4 );
            }for(Fac fact : listfac){
                vacio++;
                System.out.println("\n| Factorial No. "+ vacio);
                System.out.println("| "+fact.value1+"! ="+fact.value2);
            }if (vacio<1){
                System.out.println("<<No operations registered yet>>");
            }
        break;
        case 7:
        //nothing lol
        break;
        default:
        System.out.println("<<Enter a correct value>>");
        intV(sc);
        Mainm = sc.nextInt();
        break;
            }
            System.out.println("\n| Return to main menu?   |");
            System.out.println("| 1. Yes.......(press 1) |");
            System.out.println("| 2. Leave.....(press 2) |");
            intV(sc);
            fuga=sc.nextInt();
        }while(fuga<2);
        System.out.println(".----------------.");
        System.out.println("|   Thank you.   |");
        System.out.println("°----------------°");
        sc.close();    
    }}