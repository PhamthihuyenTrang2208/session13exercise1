package exercise01;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
public class validate {
        public static String getString(Scanner scanner,String suggest){
            String input ="";
            do{
                System.out.println(suggest);
                input= scanner.nextLine();
                if(input.isEmpty()){
                    System.out.println("Please enter a valid string");
                }else break;
            }while(true);
            return input;
        }
        public static int getInt(Scanner scanner,String suggest) {
            String input = "";
            do {
                System.out.println(suggest);
                input = scanner.nextLine();
                try {
                    if (input.isEmpty()) {
                        System.out.println("Please enter a valid integer");
                    }
                    else return  Integer.parseInt(input);
                }catch(NumberFormatException e) {
                    System.out.println("Please enter a valid integer");
                }}while(true);}
    public static LocalDate getLocalDate(Scanner scanner,String suggest) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String input = "";
            do {
                System.out.println(suggest);
                input = scanner.nextLine();
                try {
                    if (input.isEmpty()) {
                        System.out.println("Please enter a valid date");
                    } else return LocalDate.parse(input);
                } catch (DateTimeParseException e) {
                    System.out.println("Please enter a valid date");
                }
            }while(true);
    }
            }




