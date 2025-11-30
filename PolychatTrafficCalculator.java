import java.util.*;

public class PolychatTrafficCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<String> participants = new HashSet<>();
        int totalTraffic = 0;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();

            if (line.isEmpty()) continue;

            char firstChar = line.charAt(0);

            if (firstChar == '+') {
                String name = line.substring(1);
                participants.add(name);
            } else if (firstChar == '-') {
                String name = line.substring(1);
                participants.remove(name);
            } else {
                int colonIndex = line.indexOf(':');
                String sender = line.substring(0, colonIndex);
                String message = line.substring(colonIndex + 1);
                int messageLength = message.length();
                totalTraffic += messageLength * participants.size();
            }
        }

        System.out.println(totalTraffic);
    }
}
