public class Macro {
    enum Student { ID, NAME }

    enum Subject {
        KOR("국어"), ENG("영어"), MATH("수학");

        private final String name;

        Subject(String name) { this.name = name; }

        public String getName() { return name; }
    }

    enum Item { SUM, CLASS_RANK, GRADE_RANK }
}