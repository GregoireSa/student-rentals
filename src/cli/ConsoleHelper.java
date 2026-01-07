package cli;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleHelper {
    
    private final Scanner scanner = new Scanner(System.in);

    public String readLine(String prompt){
        
        System.out.print(prompt + ": ");
        
        String input = scanner.nextLine().trim();
        return input;
    }

    public int readInt(String prompt){

        // loop in case of invalid input
        while (true){
            
            System.out.print(prompt + ": ");
            String input = scanner.nextLine().trim();

            try{
                return Integer.parseInt(input);
            } catch (NumberFormatException e){
                printError("Please enter a valid integer.");
            }
        }
    }

    public BigDecimal readCurrency(String prompt){

        // loop in case of invalid input
        while (true){
            
            System.out.print(prompt + ": ");
            String input = scanner.nextLine();
            input = input.replace("£", "");
            input = input.replace("$", "").trim();

            try{
                BigDecimal value = new BigDecimal(input);
                // signum returns -1 if -ve, 1 if +ve, and 0 if zero
                if (value.signum() < 0){
                    printError("Please enter a non-negative amount.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e){
                printError("Please enter a valid amount (e.g. 12.34).");
            }
        }
    }

    public LocalDate readDate(String prompt){

        // loop in case of invalid input
        while (true){
            
            System.out.print(prompt + "(YYYY-MM-DD): ");
            String input = scanner.nextLine().trim();

            try{
                return LocalDate.parse(input);
            } catch (DateTimeParseException e){
                printError("Please enter a valid date (YYYY-MM-DD).");
            }
        }
    }

    public void title(String s){
        System.out.println("==== " + s + " ====\n");
    }

    public void text(String s){
        System.out.println(s);
    }

    public void printError(String s){
        System.err.println(s);
    }

    public void next(){
        System.err.println("\n-------------------------\n");
    }

}
