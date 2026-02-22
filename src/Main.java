import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final String REGGIE = "[AaDdIiPpQq]";
    private static ArrayList<String> list = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){

        boolean running = true;

        do{
            String choice = SafeInput.getRegExString(scanner,"Input a command: (A,D,I,P,Q)",REGGIE).toLowerCase();

            switch(choice){
                case "a":
                    addItem();
                    break;
                case "d":
                    deleteItem();
                    break;
                case "i":
                    insertItem();
                    break;
                case "p":
                    printList();
                    break;
                case "q":
                    running = quit();
                    break;
            }

        }while(running);
    }

    static void addItem(){
        String itemToAdd = SafeInput.getNonZeroLenString(scanner, "What item would you like to add to the ArrayList?");
        list.add(itemToAdd);
        System.out.println(itemToAdd + " added successfully!");
    }

    static void deleteItem(){
        int index = SafeInput.getRangedInt(scanner, "What index of the ArrayList would you like to remove?", 0, list.size());
        list.remove(index);
        System.out.println("Your item at " + String.valueOf(index) + " was removed successfully!");
        scanner.nextLine();
    }

    static void insertItem(){
        String itemToAdd = SafeInput.getNonZeroLenString(scanner, "What item would you like to add to the ArrayList?");
        int index = SafeInput.getRangedInt(scanner, "What index of the ArrayList would you like to put " + itemToAdd + " at?", 0, list.size());
        list.add(index,itemToAdd);
        System.out.println(itemToAdd + " added successfully!");
        scanner.nextLine();
    }

    static void printList(){
        System.out.println(list);
    }

    static boolean quit(){
        return !SafeInput.getYNConfirm(scanner, "Are you sure you want to quit? (Y,N)");
    }
}
