import java.util.Scanner;
import java.io.File;
public class Search {
    public static void main(String[] args) throws Exception{
        Scanner input = new Scanner(System.in);
        System.out.println("Write your command, search <pattern> <file>");
        String command = input.next();
        String pattern = input.next();
        String fileName = input.next();
        
        if(command.equals("search")){
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                if(line.contains(pattern)){
                    System.out.println(line);
                }
            }
            scanner.close();
        }
        else{
            input.close();
            throw new IllegalArgumentException("Command not found");
        }
        input.close();
    }
}