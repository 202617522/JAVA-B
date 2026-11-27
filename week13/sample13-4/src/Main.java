void main() throws IOException {
    int[] score;
    int sum;

    Input input = new Input(); // Object 생성
    score = input.readData(Subject.values().length);

    Compute compute = new Compute();
    sum = compute.calcTotal(score);

    Output output = new Output();
    output.display(score, sum);
}