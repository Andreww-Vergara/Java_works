import java.util.Scanner;
    public class Calculator2 {
        static void doubleV(Scanner sc){
            while(!sc.hasNextDouble()){
                System.out.println("<<Correct value, please>>");
                sc.next();}}
        static void intV(Scanner sc){
            while(!sc.hasNextInt()){
                System.out.println("<<Correct value, please>>");
                sc.next();}}      
        static void Submenu(Scanner sc){
            System.out.println("| What do you want to do?  |");
            System.out.println("| 1. Operation...(press 1) |");
            System.out.println("| 2. History.....(press 2) |");
            System.out.println("| 3. Leave.......(press 3) |");
            System.out.println(".--------------------------.");
            intV(sc);}
        static void Amount(Scanner sc){
            System.out.println("\n.-------------------------------.");
            System.out.println("| Put the amount of numbers you |");
            System.out.println("| want in the operation:        |");
            System.out.println(".-------------------------------.");
                intV(sc);}
        static void DF(Scanner sc){
            System.out.println("<<Enter a correct option>>");
            intV(sc);}
        static void enter(Scanner sc){
            System.out.println("\n.-------------------------.");
            System.out.println("| Continue: (Press ENTER) |");
            System.out.println(".-------------------------.");
            sc.nextLine();
            sc.nextLine();}
        static void deux(Scanner sc){
            System.out.println(".------------------------------.");
            System.out.println("| It takes at least 2 numbers. |");
            System.out.println("| Try again:                   |");
            System.out.println(".------------------------------.");
            intV(sc);}
            public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    double [] sum;
    sum = new double[0];
    double [] sub;
    sub = new double[0];
    double [] mul;
    mul = new double[0];
    double [] div;
    div = new double[0];
    long [] fac;
    fac = new long[2];
    int [] exp;
    exp = new int[0];
    boolean close=true;
    while(close==true){
        System.out.println(".-----------------------------.");
        System.out.println("| Welcome to other Calculator |");
        System.out.println("| Select an option:           |");
        System.out.println("| 1. Addition.......(press 1) |");
        System.out.println("| 2. Subtraction....(press 2) |");
        System.out.println("| 3. Multiplication.(press 3) |");
        System.out.println("| 4. Division.......(press 4) |");
        System.out.println("| 5. Factorial......(press 5) |");
        System.out.println("| 6. Exponential....(press 6) |");
        System.out.println("| 7. Operations[..].(press 7) |");
        System.out.println("| 8. History........(press 8) |");
        System.out.println("| 9. Leave..........(press 9) |");
        System.out.println("°-----------------------------°");
            intV(sc);
        int Mainm = sc.nextInt();
            switch(Mainm){
        case 1://          A D D I T I O N        S E C T I O N 
            boolean Bsum=true;
            while(Bsum==true){
                System.out.println(".--------------------------.");
                System.out.println("| ADDITION MENU            |");
                Submenu(sc);
                int Msum = sc.nextInt();
                switch(Msum){
                    case 1:
                        Amount(sc);
                        int CCsum = sc.nextInt();
                        while(CCsum < 2){
                            deux(sc);
                            CCsum = sc.nextInt();
                        }
                        sum = new double[CCsum+1];
                        double RR = 0;
                        int i= 0;
                        for( i = 0 ; i < (sum.length-1) ; i++){
                            System.out.println("| >Enter a number, please: |");
                            doubleV(sc);
                            sum [i] = sc.nextDouble();
                            RR = sum[i] + RR;
                        }
                        sum[i] = RR;
                        System.out.println(".---------------------.");
                        System.out.println("| The result of the   |");
                        System.out.println("| operation  is: "+RR);
                        System.out.println(".---------------------.");
                        enter(sc);
                    break;
                    case 2:
                    i=0;                     
                    for ( i=0; i< sum.length; i++){
                        if(i==(sum.length-1)){
                            System.out.println(sum[i]);
                        } else{
                            if(i==(sum.length-2)){
                                System.out.print(sum[i]+" = ");
                            } else{
                                System.out.print(sum[i]+" + ");
                    }}}if (i<1){
                        System.out.println("<<No operations registered yet>>");
                    }
                    enter(sc);
                    break;
                    case 3:
                        Bsum=false;
                    break;
                    default:
                        DF(sc);
                        Msum = sc.nextInt();
                    break;  
            }}
        break;
        case 2://        S U B T R A C T I O N        S E C T I O N 
        boolean Bsub=true;
            while(Bsub==true){
                System.out.println(".--------------------------.");
                System.out.println("| SUBTRATION MENU          |");
                Submenu(sc);
                int Msub = sc.nextInt();
                switch(Msub){
                    case 1:
                        Amount(sc);
                        int CCsub = sc.nextInt();
                        while (CCsub < 2){
                            deux(sc);
                            CCsub = sc.nextInt();
                        }
                        sub = new double[CCsub+1];
                        double RR = 0;
                        double Rs = 0;
                        int i= 0;
                        System.out.println("| >Enter a number, please: |");
                        doubleV(sc);
                        RR = sc.nextDouble();
                        sub[i] = RR;
                        for( i = 1 ; i < (sub.length-1) ; i++){
                            System.out.println("| >Enter a number, please: |");
                            doubleV(sc);
                            sub [i] = sc.nextDouble();
                            Rs = sub[i] + Rs ;
                        }
                        RR=RR-Rs;
                        sub[i] = RR;
                        System.out.println("\n.-------------------.");
                        System.out.println("| The result of the   |");
                        System.out.println("| operation  is: "+RR);
                        System.out.println(".---------------------.");
                        enter(sc);
                    break;
                    case 2:
                     i=0;
                    for ( i=0; i< sub.length; i++){
                        if(i==(sub.length-1)){
                            System.out.println(sub[i]);
                        } else{
                            if(i==(sub.length-2)){
                                System.out.print(sub[i]+" = ");
                            } else{
                                System.out.print(sub[i]+" - ");
                    }}}if (i<1){
                        System.out.println("<<No operations registered yet>>");
                    }
                    enter(sc);
                    break;
                    case 3:
                    Bsub=false;
                    break;
                    default:
                        DF(sc);
                        Msub = sc.nextInt();
                    break;  
            }}
        break;
        case 3://        M U L T I P L Y        S E C T I O N 
        boolean Bmul=true;
            while(Bmul==true){
                System.out.println(".--------------------------.");
                System.out.println("| MULTIPLY MENU            |");
                Submenu(sc);
                int Mmul = sc.nextInt();
                switch(Mmul){
                    case 1:
                        Amount(sc);
                        int CCmul = sc.nextInt();
                        while(CCmul < 2 ){
                            deux(sc);
                            CCmul = sc.nextInt();
                        }
                        mul = new double[CCmul+1];
                        double RR = 1;
                        int i= 0;
                        for( i = 0 ; i < (mul.length-1) ; i++){
                            System.out.println("| >Enter a number, please: |");
                            doubleV(sc);
                            mul [i] = sc.nextDouble();
                            RR = mul[i] * RR;
                        }
                        mul[i] = RR;
                        System.out.println(".---------------------.");
                        System.out.println("| The result of the   |");
                        System.out.println("| operation  is: "+RR);
                        System.out.println(".---------------------.");
                        enter(sc);
                    break;
                    case 2:
                     i=0;
                    for ( i=0; i< mul.length; i++){
                        if(i==(mul.length-1)){
                            System.out.println(mul[i]);
                        } else{
                            if(i==(mul.length-2)){
                                System.out.print(mul[i]+" = ");
                            } else{
                                System.out.print(mul[i]+" * ");
                    }}}if (i<1){
                        System.out.println("<<No operations registered yet>>");
                    }
                    enter(sc);
                    break;
                    case 3:
                    Bmul=false;
                    break;
                    default:
                        DF(sc);
                        Mmul = sc.nextInt();
                    break;  
            }}
        break;
        case 4://         D I V I S I O N        S E C T I O N 
        boolean Bdiv=true;
            while(Bdiv==true){
                System.out.println(".--------------------------.");
                System.out.println("| DIVISION MENU            |");
                Submenu(sc);
                int Mdiv = sc.nextInt();
                switch(Mdiv){
                    case 1:
                        Amount(sc);
                        int CCdiv = sc.nextInt();
                        while(CCdiv < 2){
                            deux(sc);
                            CCdiv = sc.nextInt();
                        }
                        div = new double[CCdiv+1];
                        double RR = 1;
                        double Rs = 1;
                        int i= 0;
                        System.out.println("| >Enter a number, please: |");
                        doubleV(sc);
                        RR = sc.nextDouble();
                        while(RR==0){
                            System.out.println(".----------------------.");
                            System.out.println("| Can't divide with 0. |");
                            System.out.println(".----------------------.");
                            sc.nextDouble();
                            enter(sc);
                        }
                        div[i] = RR;
                        for( i = 1 ; i < (div.length-1) ; i++){
                            System.out.println("| >Enter a number, please: |");
                            doubleV(sc);
                            div [i] = sc.nextDouble();
                            Rs = div[i] * Rs;
                        }
                        RR=RR/Rs;
                        div[i] = RR;
                        System.out.println(".---------------------.");
                        System.out.println("| The result of the   |");
                        System.out.println("| operation  is: "+RR);
                        System.out.println(".---------------------.");
                        enter(sc);
                    break;
                    case 2:
                     i=0;
                    for ( i=0; i< div.length; i++){
                        if(i==(div.length-1)){
                            System.out.println(div[i]);
                        } else{
                            if(i==(div.length-2)){
                                System.out.print(div[i]+" = ");
                            } else{
                                System.out.print(div[i]+" / ");
                    }}}if (i<1){
                        System.out.println("<<No operations registered yet>>");
                    }
                    enter(sc);
                    break;
                    case 3:
                    Bdiv=false;
                    break;
                    default:
                        DF(sc);
                        Mdiv = sc.nextInt();
                    break;
            }}
        break;
        case 5://        F A C T O R I A L          S E C T I O N 
        boolean Bfac=true;
            while(Bfac==true){
                System.out.println(".--------------------------.");
                System.out.println("| FACTORIAL MENU           |");
                Submenu(sc);
                int Mfac = sc.nextInt();
                switch(Mfac){
                    case 1:
                        System.out.println("\n.-----------------------------.");
                        System.out.println("| Put the amount of times you |");
                        System.out.println("| want to do the factorial:   |");
                        System.out.println(".-----------------------------."); 
                        intV(sc);
                        int Afor = sc.nextInt();
                        for(int a=0; a<Afor; a++){
                        fac = new long[2];
                        long RR = 1;
                        int i = 1;
                        System.out.println("\n.--------------------------------.");
                        System.out.println("| Put the number for factorial:  |");
                        System.out.println(".--------------------------------.");                        
                        fac = new long[2];
                        while(!sc.hasNextLong()){
                            System.out.println("<<Correct value, please>>");
                            sc.nextLong();
                        }
                        fac[0]= sc.nextLong();//the number doesn't stay in the array...why?
                        while(fac[i]<0){
                            System.out.println(".-------------------------.");
                            System.out.println("| Positive values, please |");
                            System.out.println(".-------------------------.");
                            sc.nextLong();
                        }
                        for ( int in=1; in<=fac[0]; in++){
                            RR = in * RR;
                        }
                        fac[i] = RR;
                        System.out.println(".---------------------.");
                        System.out.println("| The result of the   |");
                        System.out.println("| operation  is: "+RR);
                        System.out.println(".---------------------.");
                        enter(sc);
                    }
                    break;
                    case 2:
                    int i=0;
                    for ( i=0; i< fac.length; i++){
                        if(i==(fac.length-1)){
                            System.out.println(fac[i]);
                        } else{
                                System.out.print(fac[i]+"! = ");
                            } 
                    }if (i<1){
                        System.out.println("<<No operations registered yet>>");
                    }
                    enter(sc);
                    break;
                    case 3:
                    Bfac=false;
                    break;
                    default:
                        DF(sc);
                        Mfac = sc.nextInt();
                    break;  
            }}
        break;
        case 6://        E X P O N E N C I A L     S E C T I O N 
        boolean Bex=true;
        while(Bex==true){
            System.out.println(".--------------------------.");
            System.out.println("| EXPONENTIAL MENU         |");
            Submenu(sc);
            int Mexp = sc.nextInt();
            switch(Mexp){
                case 1:
                    System.out.println("\n.-----------------------------.");
                    System.out.println("| Put the amount of times you |");
                    System.out.println("| want to do exponential:     |");
                    System.out.println(".-----------------------------."); 
                    intV(sc);
                    int Aexp = sc.nextInt();
                    exp = new int[3];
                    for(int a=0; a<Aexp; a++){
                        System.out.println("\n.----------------------------------.");
                        System.out.println("| Put the number for exponential:  |");
                        System.out.println(".----------------------------------.");                        
                        intV(sc);
                        exp[0] = sc.nextInt();
                        while(exp[0]<0){
                            System.out.println(".-------------------------.");
                            System.out.println("| Positive values, please |");
                            System.out.println(".-------------------------.");
                            sc.nextInt();
                        }
                        System.out.println("\n.-------------------.");
                        System.out.println("| Put the exponent: |");
                        System.out.println(".-------------------.");
                        intV(sc);
                        exp[1] = sc.nextInt();
                        while(exp[1]<0){
                            System.out.println(".-------------------------.");
                            System.out.println("| Positive values, please |");
                            System.out.println(".-------------------------.");
                            sc.nextInt();
                        }
                        int Rs = exp[0];
                        for ( int in=0; in<exp[1]-1; in++){
                            Rs = Rs*(exp[0]);
                        }
                        exp[2] = Rs;
                        System.out.println(".---------------------.");
                        System.out.println("| The result of the   |");
                        System.out.println("| operation  is: "+Rs);
                        System.out.println(".---------------------.");
                        
                        for( long b: exp){
                            System.out.println(b);
                        }
                        enter(sc);
                    }
                break;
                case 2:
                int i=0;                     
                for ( i=0; i< exp.length; i++){
                    if(i==(exp.length-1)){
                        System.out.println(exp[i]);
                    } else{
                        if(i==(exp.length-2)){
                            System.out.print(exp[i]+" = ");
                        } else{
                            System.out.print(exp[i]+" ^ ");
                    }}}if (i<1){
                        System.out.println("<<No operations registered yet>>");
                    }
                enter(sc);
                break;
                case 3:
                Bex=false;
                break;
                default:
                    DF(sc);
                    Mexp = sc.nextInt();
                break;  
        }}
        break;
        case 7:// O P E R A T I O N S  W I T H  A R R A Y S  S E C T I O N
            boolean Bar=true;
            while(Bar==true){
            System.out.println(".--------------------------------.");
            System.out.println("| OPERATIONS BETWEEN ARRAYS MENU |");
            System.out.println("| Select an option to change:    |");
            System.out.println("| 1. Addition..........(press 1) |");
            System.out.println("| 2. Subtraction.......(press 2) |");
            System.out.println("| 3. Leave.............(press 3) |");
            System.out.println(".--------------------------------.");
            intV(sc);
            int Mar = sc.nextInt();
            switch(Mar){
                case 1:
                    System.out.println(".-------------------------.");
                    System.out.println("| OPERATION WITH ADDITION |");
                    System.out.println("| The last operation of   |");
                    System.out.println("| the sum were:           |");
                    System.out.println(".-------------------------.");
                     int i=0;                    
                for ( i=0; i< sum.length; i++){
                    if(i==(sum.length-1)){
                        System.out.println(sum[i]);
                    } else{
                        if(i==(sum.length-2)){
                            System.out.print(sum[i]+" = ");
                        } else{
                            System.out.print(sum[i]+" + ");
                }}}if (i<1){
                    System.out.println("<<No operations registered yet>>");
                    enter(sc);
                }else{
                    System.out.println(".----------------------------.");
                    System.out.println("| Give "+(sum.length-1)+ " values to sum with: |");
                    double [] x;
                    x = new double[sum.length];
                    double RR=0;
                    int a=0;
                    for( a=0; a<(sum.length-1); a++){
                        System.out.println("| >Enter a number, please: |");
                        doubleV(sc);
                        x [a] = sc.nextDouble();
                        sum[a] = sum[a] + x[a];
                        RR = sum[a] + RR;
                    }
                    x[a] = RR;
                    System.out.println(".---------------------.");
                    System.out.println("| The result of the   |");
                    System.out.println("| operation  is: "+RR);
                    System.out.println(".---------------------.");
                    enter(sc);
                    }
                break;
                case 2:
                    System.out.println(".---------------------------.");
                    System.out.println("| OPERATION WITH SUBTRATION |");
                    System.out.println("| The last operation of     |");
                    System.out.println("| the subtraction were:     |");
                    System.out.println(".---------------------------.");
                    i=0;
                    for ( i=0; i< sub.length; i++){
                        if(i==(sub.length-1)){
                            System.out.println(sub[i]);
                        } else{
                            if(i==(sub.length-2)){
                                System.out.print(sub[i]+" = ");
                            } else{
                                System.out.print(sub[i]+" - ");
                    }}}if (i<1){
                        System.out.println("<<No operations registered yet>>");
                        enter(sc);
                    }else{
                    System.out.println(".----------------------------.");
                    System.out.println("| Give "+(sub.length-1)+ " values to subtract: |");
                    int a=0;
                    double[] y;
                    y = new double[sub.length];
                    double RR=0;
                    double Rs=0;
                    System.out.println("| >Enter a number, please: |");
                    doubleV(sc);
                    y[a] = sc.nextDouble();
                    sub[a] = sub[a]-y[a];
                    RR=sub[a];
                    for( a=1; a<(sub.length-1); a++){
                        System.out.println("| >Enter a number, please: |");
                        doubleV(sc);
                        y [a] = sc.nextDouble();
                        sub[a] = sub[a] - y[a];
                        Rs = sub[a]+Rs;
                    }
                    RR=RR-Rs;
                    System.out.println(".---------------------.");
                    System.out.println("| The result of the   |");
                    System.out.println("| operation  is: "+RR);
                    System.out.println(".---------------------.");   
                    enter(sc);
                    }
                break;
                case 3:
                    Bar=false;
                break;
                default:
                    DF(sc);
                    Mar = sc.nextInt();
                break;
            }}
        case 8://         H I S T O R I A L       S E C T I O N 
        boolean Bhis=true;
            while(Bhis==true){
            System.out.println(".--------------------------------.");
            System.out.println("| HISTORIAL MENU                 |");
            System.out.println("| Wich history you want to see?  |");
            System.out.println("| 1. Addition..........(press 1) |");
            System.out.println("| 2. Subtraction.......(press 2) |");
            System.out.println("| 3. Multiplication....(press 3) |");
            System.out.println("| 4. Division..........(press 4) |");
            System.out.println("| 5. Factorial.........(press 5) |");
            System.out.println("| 6. Exponential.......(press 6) |");
            System.out.println("| 7. Leave.............(press 7) |");
            System.out.println(".--------------------------------.");
                intV(sc);
                int Mhis = sc.nextInt();
            switch (Mhis){
                case 1:
                int i=0;                    
                for ( i=0; i< sum.length; i++){
                    if(i==(sum.length-1)){
                        System.out.println(sum[i]);
                    } else{
                        if(i==(sum.length-2)){
                            System.out.print(sum[i]+" = ");
                        } else{
                            System.out.print(sum[i]+" + ");
                }}}if (i<1){
                    System.out.println("<<No operations registered yet>>");
                }
                enter(sc);
                break;
                case 2:
                i=0;
                for ( i=0; i< sub.length; i++){
                    if(i==(sub.length-1)){
                        System.out.println(sub[i]);
                    } else{
                        if(i==(sub.length-2)){
                            System.out.print(sub[i]+" = ");
                        } else{
                            System.out.print(sub[i]+" - ");
                }}}if (i<1){
                    System.out.println("<<No operations registered yet>>");
                }
                enter(sc);
                break;
                case 3:
                i=0;
                for ( i=0; i< mul.length; i++){
                    if(i==(mul.length-1)){
                        System.out.println(mul[i]);
                    } else{
                        if(i==(mul.length-2)){
                            System.out.print(mul[i]+" = ");
                        } else{
                            System.out.print(mul[i]+" * ");
                }}}if (i<1){
                    System.out.println("<<No operations registered yet>>");
                }
                enter(sc);
                break;
                case 4:
                i=0;
                for ( i=0; i< div.length; i++){
                    if(i==(div.length-1)){
                        System.out.println(div[i]);
                    } else{
                        if(i==(div.length-2)){
                            System.out.print(div[i]+" = ");
                        } else{
                            System.out.print(div[i]+" / ");
                }}}if (i<1){
                    System.out.println("<<No operations registered yet>>");
                }
                enter(sc);
                break;
                case 5:
                i=0;                     
                for ( i=0; i< fac.length; i++){
                    if(i==(fac.length-1)){
                        System.out.println(fac[i]);
                    } else{
                            System.out.print(fac[i]+"! = ");
                        } 
                }if (i<1){
                    System.out.println("<<No operations registered yet>>");
                }
                enter(sc);
                break;
                case 6:
                i=0;                     
                for ( i=0; i< exp.length; i++){
                    if(i==(exp.length-1)){
                        System.out.println(exp[i]);
                    } else{
                        if(i==(exp.length-2)){
                            System.out.print(exp[i]+" = ");
                        } else{
                            System.out.print(exp[i]+" ^ ");
                    }}}if (i<1){
                        System.out.println("<<No operations registered yet>>");
                    }
                enter(sc);
                break;
                case 7:
                Bhis=false;
                break;
                default:
                DF(sc);
                Mhis = sc.nextInt();
                break;
            }}
        break;
        case 9://         L E A V E      S E C T I O N 
        close=false;
        break;
        default:
            DF(sc);
            Mainm=sc.nextInt();
        break;
    }}
    System.out.println(".----------------.");
    System.out.println("|   Thank you.   |");
    System.out.println("°----------------°");
        sc.close();    
    }}