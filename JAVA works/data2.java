import java.util.Scanner;
import java.util.Vector;
    public class data2 {
        static void intValidation(Scanner sc){//method for validation
            while(!sc.hasNextInt()){
            System.out.println("<<Please enter an valid option>>");
            sc.next();
        }}
    static class Students{//vector of students
        int value1;//int for ID
        String value2;//string for the name
        String value3;
        int value4;
        int value5;
        String value6;
        int value7;
        String value8;
        String value9;
        String value0;
        Students(int ID, String name, String scnd, int age, int year, String month, int day, String yes, String glasses, String trans){
            value1 = ID;//give the value from the main to the vector
            value2 = name;
            value3 = scnd;
            value4 = age;
            value5 = year;
            value6 = month;
            value7 = day;
            value8 = yes;
            value9 = glasses;
            value0 = trans;
    }}
    public static void main(String[] args){//starts main
        Scanner sc  = new Scanner(System.in);//starts the scanner
        Vector<Students> list = new Vector<>();//starts the vector
            boolean menuSection = true;//this replace my do-while
        while(menuSection == true){
            System.out.println("+-----------------------+");
            System.out.println("|-WELCOME TO MAIN MENU--|");
            System.out.println("|-1. SHOW.....(Press 1)-|");
            System.out.println("|-2. ADD......(Press 2)-|");
            System.out.println("|-3. DELETE...(Press 3)-|");
            System.out.println("|-4. MODIFY...(Press 4)-|");
            System.out.println("|-5. EXIT.....(Press 5)-|");
            intValidation(sc);//validation before the scanner
            int menuChoice = sc.nextInt();
                switch(menuChoice){//starts menu options
                case 1:// S H O W  S E C T I O N
                    boolean showSection = true;
                    while(showSection == true){
                        System.out.println("+^^^^^SHOW OPTIONS^^^^+");
                        System.out.println("|-1. SHOW...(Press 1)-|");
                        System.out.println("|-2. EXIT...(Press 2)-|");
                        intValidation(sc);
                        int showChoice = sc.nextInt();
                            switch(showChoice){//SUB MENU SHOW
                            case 1://OPTION "SHOW"
                                int showCount = 0;//start in 1
                                for(Students vec : list){//vec is the connection between main and vector
                                    showCount ++;
                                    System.out.println("\n|-Student : " + showCount );
                                    System.out.println("|-> ID :  " + vec.value1 + " > Name :  " + vec.value2 +" "+ vec.value3);
                                    System.out.println("|-> Age :  " + vec.value4);//Month doesn't appear, why?
                                    System.out.println("|-> Birthday :  " + vec.value7 + "/" + vec.value6 + "/" + vec.value5);
                                    System.out.println("|-> Health status :  " + vec.value8 + " > Visibility :  " + vec.value9);
                                    System.out.println("|-> Transport to the University :  " + vec.value0 );
                                }
                                if (showCount < 1) {
                                    System.out.println("<<No students registered yet>>\n");
                                    }
                                    System.out.println("+-Press ENTER to continue-+");
                                    sc.nextLine();
                                    sc.nextLine();
                            break;
                            case 2://OPTION EXIT
                                showSection = false;
                            break;
                            default://error message
                                System.out.println("<<Please enter a valid option>>");
                            break;
                    }}
                break;
                case 2://A D D  S E C T I O N 
                    boolean addSection = true;
                    while(addSection == true){
                        System.out.println("+^^^^^ADD OPTIONS^^^^+");
                        System.out.println("|-1. ADD...(Press 1)-|");
                        System.out.println("|-2. EXIT..(Press 2)-|");
                        intValidation(sc);
                        int addChoice = sc.nextInt();
                        switch(addChoice){
                            case 1://sub menu add
                                System.out.println("+--Amount of students to add:--+");
                                intValidation(sc);
                                int addAmount = sc.nextInt();
                                for(int i = 0; i < addAmount; i++){
                                    System.out.println("+--Put the ID of the student:--+");
                                    intValidation(sc);
                                    int ID = sc.nextInt();
                                    sc.nextLine();
                                    System.out.println("+-----First name of the student------+");
                                    String name = sc.nextLine();
                                    System.out.println("+-----Second name of the student------+");
                                    String scnd = sc.nextLine();
                                    System.out.println("+--Put the age of the student:--+");
                                    intValidation(sc);
                                    int age = sc.nextInt();
                                        while(age<15||age>80){
                                            System.out.println("<<Enter a valid age>>");
                                            age = sc.nextInt();
                                        }
                                    System.out.println("+--Year of birth of the student:--+");
                                    intValidation(sc);
                                    int year= sc.nextInt();
                                    while(year<1945||year>2015){
                                        System.out.println("<<Enter a correct value>>");
                                        year = sc.nextInt();
                                    }
                                    System.out.println("+--Month of birth of the student:--+");
                                    System.out.println("+--(Jan, Feb, Mar, Apr, May, Jun)--+");
                                    System.out.println("+--(Jul, Aug, Sep, Oct, Nov, Dec)--+");
                                    String month = sc.nextLine();
                                    sc.nextLine();
                                    System.out.println("+--Day of birth of the student:--+");
                                    intValidation(sc);
                                    int day = sc.nextInt();
                                    while(day<0||day>31){
                                        System.out.println("<<Enter a correct value>>");
                                        day = sc.nextInt();
                                    }
                                    System.out.println("+--The student is disabled?--+");
                                    System.out.println("+--1. Yes...(Write it down)--+");
                                    System.out.println("+--2. No....(write HEALTHY)--+");
                                    String yes = sc.nextLine();
                                    sc.nextLine();
                                    System.out.println("+--Is the student wearing glasses?--+");
                                    System.out.println("+--1. Yes...(Write BLIND)--+");
                                    System.out.println("+--2. No...(write NORMAL)--+");
                                    String glasses = sc.nextLine();
                                    System.out.println("+--How does the student get to school?--+");
                                    System.out.println("+--(like bus, car, bike, etc..)--+");
                                    String trans = sc.nextLine();

                                        list.add(new Students(ID, name, scnd, age, year, month, day, yes, glasses, trans));
                                    System.out.println("\n+--Student added successfully!--+\n");
                                    System.out.println("+-Press ENTER to continue-+");
                                    sc.nextLine();
                                }
                            break;
                            case 2://option exit
                                System.out.println("<<Returning...>>");
                                sc.nextLine();
                                addSection = false;
                            break;
                            default:
                                System.out.println("<<Please enter a valid option>>");
                            break;
                    }}
                break;
                case 3://D E L E T E  S E C T I O N 
                    boolean delSection = true;
                    while(delSection == true){
                        System.out.println("+^^^^DELETE A STUDENT^^^+");
                        System.out.println("|-1. DELETE...(Press 1)-|");
                        System.out.println("|-2. CANCEL...(Press 2)-|");
                        intValidation(sc);
                        int delChoice = sc.nextInt();
                            switch(delChoice){//delete menu
                            case 1://delete option
                                int countRemove = 0;
                                System.out.println("+-ID of the student to delete:-+");
                                intValidation(sc);
                                int delID = sc.nextInt();
                                for (int i = 0; i < list.size(); i++){
                                    if (list.get(i).value1 == delID){
                                        System.out.println("+-The student is: > " + list.get(i).value2);
                                        System.out.println("+-Are you sure you want to delete it?-+");
                                        System.out.println("+--1. Yes...............(Press 1)-----+");
                                        System.out.println("+--2. No................(Press 2)-----+");
                                        intValidation(sc);
                                        int delChoiceD = sc.nextInt();
                                        if (delChoiceD == 1){
                                            list.remove(i);
                                                countRemove ++;
                                            System.out.println("\n+-The student removed succesfully!-+");
                                            System.out.println("+-Press ENTER to continue-+");
                                            sc.nextLine();
                                            sc.nextLine();
                                        } else{
                                            System.out.println("<<Returning...>>");
                                }}
                                if(countRemove < 1){
                                    System.out.println("<<ERROR: Student not found>>");
                                    System.out.println("+-Press ENTER to continue-+");
                                    sc.nextLine();
                                    sc.nextLine();
                               }}
                            break;
                            case 2://exit option
                                delSection = false;
                            break;
                            default:
                                System.out.println("<<Please enter a valid option>>");
                            break;
                    }}
                break;
                case 4://M O D I F Y  S E C T I O N 
                    boolean modSection = true;
                    while(modSection == true){
                        System.out.println("+^^^^MODIFY A STUDENT^^^+");
                        System.out.println("|-1. MODIFY...(Press 1)-|");
                        System.out.println("|-2. CANCEL...(Press 2)-|");
                        intValidation(sc);
                        int modChoice = sc.nextInt();
                            switch(modChoice){
                            case 1:
                                int modCount = 0;
                                        System.out.println("+--Student's ID to be modified:--+");
                                intValidation(sc);
                                int modValue = sc.nextInt();
                                for (Students vec : list){
                                    if (vec.value1==modValue){
                                        System.out.println("+--Put the new ID of the student:--+");
                                    intValidation(sc);
                                    vec.value1 = sc.nextInt();
                                    sc.nextLine();
                                    System.out.println("+-----First name of the new student------+");
                                    vec.value2 = sc.nextLine();
                                    System.out.println("+-----Second name of the new student------+");
                                    vec.value3 = sc.nextLine();
                                    System.out.println("+--Put the age of the new student:--+");
                                    intValidation(sc);
                                    vec.value4 = sc.nextInt();
                                        while(vec.value4<15||vec.value4>80){
                                            System.out.println("<<Enter a valid age>>");
                                            vec.value4 = sc.nextInt();
                                        }
                                    System.out.println("+--Year of birth of the new student:--+");
                                    intValidation(sc);
                                    vec.value5= sc.nextInt();
                                    while(vec.value5<1945||vec.value5>2015){
                                        System.out.println("<<Enter a correct value>>");
                                        vec.value5 = sc.nextInt();
                                    }
                                    System.out.println("+--Month of birth of the new student:--+");
                                    System.out.println("+--(Jan, Feb, Mar, Apr, May, Jun)-----+");
                                    System.out.println("+--(Jul, Aug, Sep, Oct, Nov, Dec)----+");
                                    vec.value6 = sc.nextLine();
                                    sc.nextLine();
                                    System.out.println("+--Day of birth of the new student:--+");
                                    intValidation(sc);
                                    vec.value7 = sc.nextInt();
                                    while(vec.value7<0||vec.value7>31){
                                        System.out.println("<<Enter a correct value>>");
                                        vec.value7 = sc.nextInt();
                                    }
                                    System.out.println("+--The new student is disabled?--+");
                                    System.out.println("+--1. Yes...(Write it down)--+");
                                    System.out.println("+--2. No....(write HEALTHY)--+");
                                    vec.value8 = sc.nextLine();
                                    sc.nextLine();
                                    System.out.println("+--Is the new student wearing glasses?--+");
                                    System.out.println("+--1. Yes...(Write BLIND)--+");
                                    System.out.println("+--2. No...(write NORMAL)--+");
                                    vec.value9 = sc.nextLine();
                                    System.out.println("+--How does the new student get to school?--+");
                                    System.out.println("+--(like bus, car, bike, etc..)--+");
                                    vec.value0 = sc.nextLine();
                                    System.out.println("\n+--New student added successfully!--+\n");
                                    System.out.println("+-Press ENTER to continue-+");
                                    sc.nextLine();
                                        modCount ++;
                                    }
                                    if(modCount < 1){
                                        System.out.println("<<Can't find the student>>");
                                        System.out.println("+-Press ENTER to continue-+");
                                        sc.nextLine();
                                }}
                            break;
                            case 2:
                                modSection = false;
                            break;
                            default:
                                System.out.println("<<Please enter a valid option>>");
                            break;
                    }}
                break;
                case 5:
                    menuSection = false;
                break;
                default:
                    System.out.println("<<Please enter a valid option>>");
                break;
}
    System.out.println("+-------+");
    System.out.println("+--Bye--+");
    System.out.println("+-------+");
}}}