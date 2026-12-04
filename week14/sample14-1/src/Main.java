void main() throws IOException {
    String[][] classA = new String[][] {{"1111","홍길동"},{"1222","박길동"},{"1333","정길동"},{"1444","김길동"},{"1555","함길동"}};
    String[][] classB = new String[][] {{"2111","한길동"},{"2222","이길동"},{"2333","허길동"},{"2444","나길동"},{"2555","고길동"},{"2666","황길동"}};

    String[][][] grade1 = new String[][][] {classA, classB};
    int size = classA.length;
    if (classA.length < classB.length)
        size = classB.length;

    int[][][] score = new int[grade1.length][size][Macro.Subject.values().length];
    int[][][] result = new int[grade1.length][size][Macro.Item.values().length];
    float[][] avg = new float[grade1.length][size];
    float[] classAvg = new float[grade1.length];

    Input input = new Input();
    for (int i = 0; i < grade1.length; i++) {
        input.readData(i + 1, grade1[i], score[i]);
    }

    Process process = new Process();
    process.total(score, result);
    process.classRanking(score, result);
    process.gradeRanking(score, result);
    process.average(result, avg);
    process.classAverage(grade1, avg, classAvg);

    Output output = new Output();
    output.display(grade1, score, result, avg, classAvg);
}