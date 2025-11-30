import java.util.*;

public class AlcoholLawChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<String> alcoholDrinks = new HashSet<>(Arrays.asList(
            "ABSINTH", "BEER", "BRANDY", "CHAMPAGNE", "GIN", 
            "RUM", "SAKE", "TEQUILA", "VODKA", "WHISKEY", "WINE"
        ));
        int n = Integer.parseInt(scanner.nextLine());
        int checksNeeded = 0;
        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            if (Character.isDigit(line.charAt(0))) {
                int age = Integer.parseInt(line);
                if (age < 18) {
                    checksNeeded++;
                }
            } else {
                if (alcoholDrinks.contains(line)) {
                    checksNeeded++;
                }
            }
        }
        System.out.println(checksNeeded);
    }
}
