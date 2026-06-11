import java.util.Scanner;
import java.util.Vector;

public class Structures {
    static void intValidation(Scanner sc){
        while (!sc.hasNextInt()){
            System.out.println("<<Enter a correct value>>");
            sc.next();
        }}
    static class Alumnos{
        String value1;
        Alumnos (String name){
            value1 = name;
        }
    static class Age{
        int value2;
        Age (int edad){
            value2 = edad;
        }
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        Vector <Alumnos> lista =new Vector<>();
        Vector <Age> list =new Vector<>();
int pan=0;
        do{//the famous do-while
System.out.println("--------Welcome--------");
System.out.println("---Select an option----");
System.out.println("-1. Show.....(Press 1)-");
System.out.println("-2. Add......(Press 2)-");
System.out.println("-3. Delete...(Press 3)-");
System.out.println("-4. Modify...(Press 4)-");
System.out.println("-----------------------");
//menu of options
intValidation(sc);
int choix =sc.nextInt();
        switch(choix){
            case 1: //Show
            System.out.println("---You chose Show---");

            for(Alumnos a : lista){//as the example
                System.out.println("Hello " + a.value1);
            
            }//there are shown apart of the age
            for(Age b : list){//made by myself as I understood the other
                System.out.println("You are " + b.value2 + " years old.");
            }//first appears all names, then all ages
            break;
            
            case 2://add
            System.out.println("---You chose Add---");
            System.out.println("Amount of students:");
            //if I ask 10, they'll ask 10 each time
            intValidation(sc);
            int amountAdd = sc.nextInt();

sc.nextLine();
for (int i = 0; i < amountAdd; i++){
        System.out.println("--Name of the student:--");
        String name = sc.nextLine();//String can´t validate
        lista.add(new Alumnos(name));
        
        System.out.println("--Age of the student:--");
       intValidation(sc); 
        int edad = sc.nextInt();
        sc.nextLine();
        list.add(new Age(edad));
    }
            break;
            case 3://delete
            System.out.println("--Here you can delete a student--");
            System.out.println("------This is not ready yet------");
            System.out.println("---------Try another day---------\n");
            break;
            case 4://modify
            System.out.println("--Here you can modify a student--");
            System.out.println("------This is not ready yet------");
            System.out.println("---------Try another day---------\n");
            break;
            default: System.out.println("<<Put a valid option>>");
        }
System.out.println("------Get to main menu?------");
System.out.println("-1. Go to menu....(Press 1)--");
System.out.println("-2. Leave.........(Press 2)--");
intValidation(sc);
pan = sc.nextInt();
}
while(pan!=2);
sc.close();
}}}}