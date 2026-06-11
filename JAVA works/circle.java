import java.util.Scanner;

public class Arrays {
    public static void main (String[]args){
        Scanner sc = new Scanner (System.in);
        double [] values ;
        values = new double[2];
        int [] entero;
        entero = new int[2];
        for(int i = 0; i< values.length; i++ ){
            System.out.println("double number");          
            values[i] = sc.nextDouble();
            System.out.println("integer number");          
            entero[i] = sc.nextInt();
        }
        for (double a: values){
            System.out.println(a);
        }
        for (int b: entero){
            System.out.println(b);
        }
        sc.close();
    }
}