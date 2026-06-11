import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {  
        
        int sipirili;//declarate before the do-while
        do{//make the loop back to menu
            System.out.println(".-----------------------------.");
            System.out.println("|  Welcome to the Calculator  |");
            System.out.println("| Select an option:           |");
            System.out.println("| 1. Addition.......(press 1) |");
            System.out.println("| 2. Subtraction....(press 2) |");
            System.out.println("| 3. Multiplication.(press 3) |");
            System.out.println("| 4. Division.......(press 4) |");
            System.out.println("| 5. Factorial......(press 5) |");
            System.out.println("| 6. Leave..........(press 6) |");
            System.out.println("°-----------------------------°");
            //start
            int choix = sc.nextInt();//options
                
            while(choix<1||choix>6){//range of valid options
                System.out.println(" <<Put a valid value, please>> ");
                choix = sc.nextInt();//repeat
                }

                switch(choix){//depending of the menu
        case 1://sum                         

            System.out.println(".-----------------------------.");
            System.out.println("| You chose ADDITION          |");            
            System.out.println("| Put the amount of numbers   |");
            System.out.println("| to add:                     |");
            int combien = sc.nextInt();//amount, not the operation

            while(combien<2){//only correct values
                System.out.println(" <<Put a valid value, please>> ");
                combien = sc.nextInt();//repeat
                }
            System.out.println(".-----------------------------.");
            System.out.println("| Put the first number to add:|");
            int sum1 = sc.nextInt();//first number out of the loop
            
                while(sum1<0){//positive values
                System.out.println(" <<Positive, please>> ");
                sum1 = sc.nextInt();//repeat
                }
                for (int i=1; i<combien; i++){//loop in 1, we have 1

                System.out.println(".-----------------------------.");
                System.out.println("| Put the next number to add: |");
                int sumx = sc.nextInt();//different values
                    while(sumx<0){//only positive values
                    System.out.println(" <<Positive, please>> ");
                    sumx = sc.nextInt();//repeat
                    }        

                sum1 = sum1 + sumx;//operation
                }                   

            System.out.println(".----------------");
            System.out.println("| The result is: " + sum1);
            System.out.println("'----------------");//results

            System.out.println(".-----------------------------.");
            System.out.println("| What do you want to do now? |");
            System.out.println("| 1. Keep adding....(press 1) |");
            System.out.println("| 2. Leave..........(press 2) |");
                            //menu
            int choix1 = sc.nextInt();//choice
                while(choix1<1||choix1>2){//valid values
                System.out.println(" <<Put a valid value, please>> ");
                choix1 = sc.nextInt();//repeat
                }
            while(choix1!=2){//loop

                System.out.println(".-----------------------------.");
                System.out.println("| Put the amount of numbers   |");
                System.out.println("| to keep adding:             |");
               //operation with the last result
            int combien1 = sc.nextInt();
                while(combien1<1){//range of options
                System.out.println(" <<Put a valid value, please>> ");
                combien1 = sc.nextInt();//repeat
                }
                for (int i=0; i<combien1; i++){//start in 0

                System.out.println(".-----------------------------.");
                System.out.println("| Put the next number to add: |");
                int sumx = sc.nextInt();//several numbers
                    while(sumx<0){
                    System.out.println(" <<Positive, please>> ");
                    sumx = sc.nextInt();//only positives
                    } 
                sum1 = sum1 + sumx;//operation
                }                   

                System.out.println(".----------------");
                System.out.println("| The result is: " + sum1);
                System.out.println("'----------------");//result
    
                System.out.println(".-----------------------------.");
                System.out.println("| What do you want to do now? |");
                System.out.println("| 1. Keep adding....(press 1) |");
                System.out.println("| 2. Leave..........(press 2) |");
                        //menu
                choix1 = sc.nextInt();
                    while(choix1<1||choix1>2){
                    System.out.println(" <<Put a valid value, please>> ");
                    choix1 = sc.nextInt();//range of options
                    } 
            }//finish loop
        break;//finish sum
        case 2://subtraction                 
            System.out.println(".-----------------------------.");      
            System.out.println("| You chose SUBTRACTION       |");                        
            System.out.println("| <<Put positive values>>     |");
            System.out.println("| Put the fist number to      |");
            System.out.println("| subtract:                   |");
            int mois = sc.nextInt();//choice

                while(mois<0){//valid option
                System.out.println(" <<Positive, please>> ");
                mois = sc.nextInt();//repeat
                }

            System.out.println(".-----------------------------.");
            System.out.println("| Put the amount of number    |");
            System.out.println("| to subtract:                |");
            int combien1 = sc.nextInt();//choice
                while(combien1<1){//valid number
                System.out.println(" <<Put a valid value, please>> ");
                combien1 = sc.nextInt();//repeat
                }                                
                for (int i=0; i<combien1; i++){//for start in 0
                System.out.println(".-----------------------------.");
                System.out.println("| Put a number to subtract:   |");
                int moisx = sc.nextInt();//choice

                    while(moisx<0){//only positive numbers
                        System.out.println(" <<Positive, please>> ");
                        moisx = sc.nextInt();
                    }

                mois = mois - moisx;//operation
                }                   
                System.out.println(".----------------");
                System.out.println("| The result is: " + mois);
                System.out.println("'----------------");//result
                System.out.println(".-----------------------------.");
                System.out.println("| What do you want to do now? |");
                System.out.println("| 1. Keep working...(press 1) |");
                System.out.println("| 2. Leave..........(press 2) |");
                //menu
            int choix2 = sc.nextInt();//choice
                while(choix2<1||choix2>2){
                System.out.println(" <<Put a valid value, please>> ");
                choix2 = sc.nextInt();//range of options
                }
            while(choix2!=2){//continue with the last result
                System.out.println(".-----------------------------.");
                System.out.println("| Put the amount of number    |");
                System.out.println("| to keep subtracting:        |");           
                int combien2 = sc.nextInt();
                    while(combien2<1){//vallid number
                    System.out.println(" <<Put a valid value, please>> ");
                    combien2 = sc.nextInt();//repeat
                    }

                for (int i=0; i<combien2; i++){//start in 0
                    System.out.println(".-----------------------------.");
                    System.out.println("| Put a number to subtract:   |");
                    int moisx = sc.nextInt();
                        while(moisx<0){//just positive values
                        System.out.println(" <<Positive, please>> ");
                        moisx = sc.nextInt();
                        }
                mois = mois - moisx;//operation
            }                   
                System.out.println(".----------------");
                System.out.println("| The result is: " + mois);
                System.out.println("'----------------");//result
                System.out.println(".-----------------------------.");
                System.out.println("| What do you want to do now? |");
                System.out.println("| 1. Keep working...(press 1) |");
                System.out.println("| 2. Leave..........(press 2) |");
              //menu
            choix2 = sc.nextInt();//choice
            while(choix2<1||choix2>2){//range of options
                System.out.println(" <<Put a valid value, please>> ");
                choix2 = sc.nextInt();//repeat
                }
            }
            break;//finish subtraction
        case 3://multiplication

            System.out.println(".-----------------------------.");
            System.out.println("| You chose MULTIPLICATION    |");            
            System.out.println("| Put the amount of numbers   |");
            System.out.println("| to multiplicate:            |");
            int combien2 = sc.nextInt();//amount, not the operation
                while(combien2<2){
                System.out.println(" <<Put a valid value, please>> ");
                combien2 = sc.nextInt();//it takes at least 2
                }
            System.out.println(".-----------------------------.");
            System.out.println("| Put the first number to     |");
            System.out.println("| multiplicate:               |");
            int mul = sc.nextInt();//positive or negative
                    
                for (int i=1; i<combien2; i++){

                System.out.println(".-----------------------------.");
                System.out.println("| Put the next number:        |");
                int mulx = sc.nextInt();

                mul = mul * mulx;
                }                   

            System.out.println(".----------------");
            System.out.println("| The result is: " + mul);
            System.out.println("'----------------");

            System.out.println(".-----------------------------.");
            System.out.println("| What do you want to do now? |");
            System.out.println("| 1. Keep working...(press 1) |");
            System.out.println("| 2. Leave..........(press 2) |");
                        
            int choix3 = sc.nextInt();
                while(choix3<1||choix3>2){
                System.out.println(" <<Put a valid value, please>> ");
                choix3 = sc.nextInt();
                }
                while(choix3!=2){      

                System.out.println(".-----------------------------.");
                System.out.println("| Put the amount of numbers   |");
                System.out.println("| to keep multiplying:        |");
                int combien3 = sc.nextInt();//continue with last result
                    while(combien3<1){//at least 1
                    System.out.println(" <<Put a valid value, please>> ");
                    combien3 = sc.nextInt();//repeat
                    }
                    for (int i=0; i<combien3; i++){

                    System.out.println(".-----------------------------.");
                    System.out.println("| Put the next number:        |");
                    int mulx = sc.nextInt();
                    mul = mul * mulx;//operation
                    }                       

                System.out.println(".----------------");
                System.out.println("| The result is: " + mul);
                System.out.println("'----------------");//result

            System.out.println(".-----------------------------.");
            System.out.println("| What do you want to do now? |");
            System.out.println("| 1. Keep working...(press 1) |");
            System.out.println("| 2. Leave..........(press 2) |");
                    //menu
            choix3 = sc.nextInt();//choice
        }    
            while(choix3<1||choix3>2){
            System.out.println(" <<Put a valid value, please>> ");
            choix3 = sc.nextInt();
            }
            break;//multiplication ends
    case 4://division

        System.out.println(".-----------------------------.");
        System.out.println("| You chose DIVISION          |");            
        System.out.println("| Put the first number to     |");
        System.out.println("| divide:                     |");
        int div = sc.nextInt();//first number, not amount
            while(div==0){
            System.out.println(" <<Put a valid value, please>> ");
            div = sc.nextInt();//repeat
            }

        System.out.println(".-----------------------------.");
        System.out.println("| Put the next number:        |");   
            int divx = sc.nextInt();
                while(divx==0){
                System.out.println(" <<Put a valid value, please>> ");
                divx = sc.nextInt();//repeat
                }

        System.out.println(".-----------------------------.");
        System.out.println("| Select the operation you    |");
        System.out.println("| are searching for:          |");
        System.out.println("| 1. "+ div + " / " + divx);//chose who divide who
        System.out.println("| 2. "+ divx + " / " + div);

            int tot;//declarate before the if
        int vid = sc.nextInt();
            while(vid<1||vid>2){//range of options
            System.out.println(" <<Put a valid value, please>> ");
            vid = sc.nextInt();//repeat
            }
            if(vid ==1){//first option
                tot = div/divx;
            }else{//as well, 2
                tot = divx/div;
            }
                                   
        System.out.println(".----------------");
        System.out.println("| The result is: " + tot);
        System.out.println("'----------------");//result
        System.out.println(".-----------------------------.");
        System.out.println("| What do you want to do now? |");
        System.out.println("| 1. Keep working...(press 1) |");
        System.out.println("| 2. Leave..........(press 2) |");
                //menu 
        int choix4 = sc.nextInt();//choice
            while(choix4<1||choix4>2){//range of options
            System.out.println(" <<Put a valid value, please>> ");
            choix4 = sc.nextInt();//repeat
            }
                while(choix4!=2){//choice
                System.out.println(".-----------------------------.");
                System.out.println("| Put the next number:        |");   
                divx = sc.nextInt();
                    while(divx==0){//can't divide with 0
                    System.out.println(" <<Put a valid value, please>> ");
                    choix3 = sc.nextInt();
                    }
                tot = tot/divx;//operation                               

                System.out.println(".----------------");
                System.out.println("| The result is: " + tot);
                System.out.println("'----------------");//result
        System.out.println(".-----------------------------.");
        System.out.println("| What do you want to do now? |");
        System.out.println("| 1. Keep working...(press 1) |");
        System.out.println("| 2. Leave..........(press 2) |");
        choix4 = sc.nextInt();
            while(choix4<1||choix4>2){
            System.out.println(" <<Put a valid value, please>> ");
            choix4 = sc.nextInt();
            }
        }
    break;//Finish division
    case 5://factorial
    int nopo;
        System.out.println(".-----------------------------.");
        System.out.println("| You chose FACTORIAL         |");            
    do{ System.out.println("| Put the number to do the    |");
        System.out.println("| factorial:                  |");
        System.out.println("| <<Put positive values>>     |");
        int fac = sc.nextInt();
        long rfac=1;
        for (int in=1; in<=fac; in++){
            rfac=in*rfac;
        }
        System.out.println("\n.-------------.");
        System.out.println("| The result of |");
        System.out.println("| "+fac+"! is: "+ rfac+"\n");
        System.out.println("| Continue: (Press ENTER) |");
        sc.nextLine();
        System.out.println(".-----------------------------.");
        System.out.println("| What do you want to do now? |");
        System.out.println("| 1. Other number...(press 1) |");
        System.out.println("| 2. Leave..........(press 2) |");
        nopo = sc.nextInt();
            while(nopo<1||nopo>2){
            System.out.println(" <<Put a valid value, please>> ");
            nopo = sc.nextInt();
            }
        }while (nopo<2);
                }
    
    System.out.println(".-----------------------------.");
    System.out.println("| Sure you want to leave?     |");
    System.out.println("| Back to start.....(press 1) |");
    System.out.println("| Leave.............(press 2) |");
    //last menu
     sipirili = sc.nextInt();//choice
     while(sipirili<1||sipirili>2){
        System.out.println(" <<Put a valid value, please>> ");
        sipirili = sc.nextInt();
        }
        }
while (sipirili < 2);

System.out.println(".----------------.");
System.out.println("|   Thank you.   |");
System.out.println("°----------------°");//last message
    

}}}//program ends
//like & sub