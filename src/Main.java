import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //Using this constructor to read user input
        Scanner sc = new Scanner(System.in);

        //Gathering user input 
        System.out.println("\nBem-vindo a empresa ---, por favor digite anos de experiencia e quantidade de projetos de programacao:");
        double yearsOfExperience = sc.nextDouble();
        int project = sc.nextInt();

        //Appling if-else to print in console the two different professional levels 
        if (yearsOfExperience >1 && (project > 2)){
            System.out.println("--- Junior ---");
        }
        else{
            System.out.println("--- Estagiario ---");
            }
        
        //Properly closing utility from java.util package used in this exercise
        sc.close();
    }
}
