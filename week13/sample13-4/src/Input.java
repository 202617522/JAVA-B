import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Input {
    public static int[] readData(int length) throws IOException {
        Scanner keyboard = new Scanner(System.in);
        int[] score = new int[length];
        int count = 0;

        while (count < length) {
            try {
                System.out.printf("%s 성적 입력 : ", Subject.values()[count]);
                score[count] = keyboard.nextInt();

                if (score[count] < 0 || score[count] > 100) {
                    System.err.print("ERROR : 양수 이어야지");
                    System.in.read();
                } else {
                    count++;
                }
            } catch (InputMismatchException e) {
                keyboard.nextLine();
                System.err.print("ERROR : 숫자가 아니네");
                System.in.read();
            }
        }
        return score;
    }
}