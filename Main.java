import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ScoreSource liveScore = new ScoreSource();
        ScoreListener observer1 = new Subscriber();
        ScoreListener observer2 = new Subscriber();

        liveScore.add(observer1);
        liveScore.add(observer2);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Score ");
        String in = scanner.nextLine();
        while (!in.isEmpty()) {
            liveScore.setScoreLine(in);
            System.out.print("Enter Score ");
            in = scanner.nextLine();
        }
        scanner.close();
    }
}