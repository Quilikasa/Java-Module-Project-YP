import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Race race = new Race();
        race.setParticipantsFromConsole(scanner);

        String winnerName = race.calculateWinnerAndGetName();
        System.out.println("Самая быстрая машина: " + winnerName);

        scanner.close();
    }
}