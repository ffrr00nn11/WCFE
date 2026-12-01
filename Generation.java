import java.util.Scanner;

public class Generation {

public static void main(String[] args) {
    final double Echange_rate = 0.8729;
    final int Current_year = 2026;

Scanner keyboard = new Scanner(System.in);

String fullName;
int birthYear;
double salaryUSD;
double salaryEUR;
String generation;
String repeat;
System.out.println("-------------------------------------------------------------");

System.out.println("Welcome to the Employee Generation App");

System.out.println("-------------------------------------------------------------");
do {
System.out.println(" ");
System.out.println("Enter the employee's full name:");
fullName = keyboard.nextLine();
System.out.println("Enter the employee's Birth Year:");
birthYear = keyboard.nextInt();
System.out.println("Enter the employee's salary in US dollars:");
salaryUSD = keyboard.nextDouble();
keyboard.nextLine();
salaryEUR = salaryUSD * Echange_rate;

int age = 2027 - birthYear;
System.out.println("Hello " + fullName);
System.out.println(" ");
System.out.println("Enter the year of birth:");
System.out.println("You were born in " + birthYear);
System.out.println("You are " + age + " years old.");
System.out.println(" ");

if (birthYear <= 1945) {
generation = "Silent Generation";
} else if (birthYear <= 1963) {
generation = "Baby Boomers Generation";
} else if (birthYear <= 1980) {
generation = "Generation X";
} else if (birthYear <= 1995) {
generation = "Generation Y";
} else if (birthYear <= 2011) {
generation = "Generation Z";
} else if (birthYear <= 2027) {
generation = "Generation Alpha";
} else {
generation = "Unknown Generation";
}
System.out.println("\n---------------------------Employee Details-------------------------------");
System.out.printf(" Name: " + fullName + "\n");
System.out.printf(" Year of birth: " + birthYear + " "+ "\n");
System.out.printf(" Age in: " + Current_year + " " + age + "\n");
System.out.printf(" Generation: " + generation + "\n");
System.out.printf(" Salary (US$): $%.2f%n", salaryUSD);
System.out.printf(" Salary (EURO€): $%.2f%n", salaryEUR);     
System.out.println("----------------------------------------------------------------------------");
System.out.println("");

System.out.println("Process another employee? (Y/y = Yes) any key to Exit:");
repeat = keyboard.nextLine();
if (!repeat.equalsIgnoreCase("Y")) {
System.out.println("\n Thank you for using the program :) Goodbye!\n");
}
} while (repeat.equalsIgnoreCase("Y"));

System.out.println("\n Thank you for using the program :) Goodbye!\n");

System.out.println("^_^");
        }
    }