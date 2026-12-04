public class Output {
    protected void display(String[][][] grade1, int[][][] score, int[][][] result, float[][] avg, float[] classAvg) {
        for (int i = 0; i < grade1.length; i++) {
            line('*', 53);
            System.out.println(" 학번  이름 국어 영어 수학 합계   평균 학급석차 학년석차");
            line('*', 53);
            for (int j = 0; j < grade1[i].length; j++) {
                System.out.printf(" %4s %3s %3d %3d %3d %4d %6.2f   %4d   %4d\n",
                        grade1[i][j][Macro.Student.ID.ordinal()],
                        grade1[i][j][Macro.Student.NAME.ordinal()],
                        score[i][j][Macro.Subject.KOR.ordinal()],
                        score[i][j][Macro.Subject.ENG.ordinal()],
                        score[i][j][Macro.Subject.MATH.ordinal()],
                        result[i][j][Macro.Item.SUM.ordinal()],
                        avg[i][j],
                        result[i][j][Macro.Item.CLASSRANK.ordinal()],
                        result[i][j][Macro.Item.GRADERANK.ordinal()]);
            }
            line('*', 53);
            System.out.printf(" %d반 학급 평균 : %.2f\n\n", i + 1, classAvg[i]);
        }
    }

    private void line(char ch, int count) {
        for (int i = 0; i < count; i++)
            System.out.print(ch);
        System.out.println();
    }
}