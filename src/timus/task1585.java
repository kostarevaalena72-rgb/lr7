package timus;

import java.util.Scanner;

public class task1585 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int n = scanner.nextInt();
        scanner.nextLine();


        int emperorCount = 0;
        int littleCount = 0;
        int macaroniCount = 0;


        for (int i = 0; i < n; i++) {
            String penguinType = scanner.nextLine().trim();

            if (penguinType.equals("Emperor Penguin")) {
                emperorCount++;
            } else if (penguinType.equals("Little Penguin")) {
                littleCount++;
            } else if (penguinType.equals("Macaroni Penguin")) {
                macaroniCount++;
            }
        }


        String mostPopular;
        if (emperorCount > littleCount && emperorCount > macaroniCount) {
            mostPopular = "Emperor Penguin";
        } else if (littleCount > emperorCount && littleCount > macaroniCount) {
            mostPopular = "Little Penguin";
        } else {
            mostPopular = "Macaroni Penguin";
        }


        System.out.println(mostPopular);

        scanner.close();
    }
}

