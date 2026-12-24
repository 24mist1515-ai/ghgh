import java.util.Random;
import java.util.Scanner;

/*
 * GitHub Pages는 Java 서버를 실행하지 않습니다.
 * 이 파일은 Java 학습 및 로컬 실행용 구구단 퀴즈 예제입니다.
 */
public class MathPracticeProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int first = random.nextInt(8) + 2;
        int second = random.nextInt(9) + 1;
        int answer = first * second;

        System.out.println("=== 수학 풀기 ===");
        System.out.println(first + " × " + second + " = ?");
        System.out.print("정답을 입력하세요: ");

        if (scanner.hasNextInt()) {
            int userAnswer = scanner.nextInt();
            if (userAnswer == answer) {
                System.out.println("정답입니다! 잘했어요.");
            } else {
                System.out.println("아쉽지만 오답이에요.");
                System.out.println("정답은 " + answer + "입니다.");
            }
        } else {
            System.out.println("숫자로 입력해 주세요.");
        }

        scanner.close();
    }
}
