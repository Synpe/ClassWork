import java.util.Scanner;

public class Input {
    private Scanner keyboard = new Scanner(System.in);

    protected void readData(int classRoom, String[][] students, int[][] data) {
        Macro.Subject[] subjects = Macro.Subject.values();

        System.out.printf("***** %d반 성적 입력 *****\n", classRoom);

        for (int i = 0; i < students.length; i++) {
            String studentName = students[i][Macro.Student.NAME.ordinal()];
            int j = Macro.Subject.KOR.ordinal();

            while (j < subjects.length) {
                System.out.printf("%s 학생 %s과목 성적 입력: ",
                        studentName, subjects[j].getName());

                if (!keyboard.hasNextInt()) {
                    keyboard.next(); // 잘못된 입력 버리기
                    System.err.println("ERROR: 숫자를 입력하세요.");
                    continue;
                }

                int score = keyboard.nextInt();

                if (score >= 0 && score <= 100) {
                    data[i][j] = score;
                    j++;
                } else {
                    System.err.println("ERROR: 0 ~ 100 사이의 값을 입력하세요.");
                }
            }
        }
    }
}