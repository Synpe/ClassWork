public class Process {
    protected void total(int[][][] score, int[][][]) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                for (int k = Macro.Subject.KOR.ordinal(); k < Macro.Subject.MATH.ordinal(); k++) {
                    result[i][j][Macro.Item.SUM.ordinal()] += score[i][j][k];
                }
            }
        }

        protected void classRanking(String[][][] grade, int[][][] scroe, int[][][] result) {
            for (int i = 0; i < score.length; i++) {
                for (int j = 0; j < score[i].length - 1; j++) {
                    for (int k = 1; k < score[i].length -1; k++) {
                        if (result[i][j][k] > result[i][j][k+1]) {
                            String[] temp = grade[j][k];
                            grade[j][k] = grade[j][k+1];
                            grade[j][k+1] = temp;

                            int[] test = score[j][k];
                            score[j][k] = score[j][k+1];
                            score[j][k+1] = test;

                            test = result[j][k];
                            result[j][k] = result[j][k+1];
                            result[j][k+1] = test;
                        }
                    }
                }
            }
        }
        for (int i = 0; i < grade.length; i++) {
            for (int j = 0; j < grade[i].length - 1; j++) {
                result[i][j][Macro.Item.CLASS_RANK.ordinal()] = j +1;
            }


        for (int i = 0; i < grade.length; i++) {
            for (int j = 0; j < grade[i].length - 1; j++) {
                if (score[i][j + 1][Macro.Item.SUM.ordinal()] == score[i][j][Macro.Item.SUM.ordinal()]) {
                    result[i][j+1][Macro.Item.CLASS_RANK.ordinal()] =
                            result[i][j+1][Macro.Item.CLASS_RANK.ordinal()];
                }
            }
        }
    }
    }
    public void gradeRanking(int[][][] score, int[][][] result) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[j].length; j++) {
                result[i][j][Macro.Item.GRADE_RANK.ordinal()] = 1;
                for (int k =0; k < score.length; k++) {
                    for (int l = 0; l < score[l].length; l++) {
                        result[i][j][Macro.Item.GRADE_RANK.ordinal()] = 1;
                    }
                }
            }
        }
    }
}