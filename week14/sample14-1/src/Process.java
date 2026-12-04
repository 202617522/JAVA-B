public class Process {

    protected void total(int[][][] score, int[][][] result) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                for (int k = Macro.Subject.KOR.ordinal(); k <= Macro.Subject.MATH.ordinal(); k++) {
                    result[i][j][Macro.Item.SUM.ordinal()] += score[i][j][k];
                }
            }
        }
    }

    protected void classRanking(int[][][] score, int[][][] result) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                result[i][j][Macro.Item.CLASSRANK.ordinal()] = 1;
                for (int k = 0; k < score[i].length; k++) {
                    if (result[i][j][Macro.Item.SUM.ordinal()] < result[i][k][Macro.Item.SUM.ordinal()]) {
                        result[i][j][Macro.Item.CLASSRANK.ordinal()]++;
                    }
                }
            }
        }
    }

    protected void gradeRanking(int[][][] score, int[][][] result) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                result[i][j][Macro.Item.GRADERANK.ordinal()] = 1;
                for (int k = 0; k < score.length; k++) {
                    for (int l = 0; l < score[k].length; l++) {
                        if (result[i][j][Macro.Item.SUM.ordinal()] < result[k][l][Macro.Item.SUM.ordinal()]) {
                            result[i][j][Macro.Item.GRADERANK.ordinal()]++;
                        }
                    }
                }
            }
        }
    }

    protected void average(int[][][] result, float[][] avg) {
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                avg[i][j] = (float) result[i][j][Macro.Item.SUM.ordinal()] / Macro.Subject.values().length;
            }
        }
    }

    protected void classAverage(String[][][] grade, float[][] avg, float[] classAvg) {
        for (int i = 0; i < grade.length; i++) {
            float sum = 0;
            for (int j = 0; j < grade[i].length; j++) {
                sum += avg[i][j];
            }
            classAvg[i] = sum / grade[i].length;
        }
    }
}