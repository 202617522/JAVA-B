void main() {
    Scanner keyboard = new Scanner(System.in);

    String isbn;
    int[] number = new int[12];
    int[] weight = new int[12];

    int sum = 0;
    int check;

    System.out.print("ISBN 앞 12자리 입력: ");
    isbn = keyboard.nextLine();

    for (int i = 0; i < 12; i++) {
        number[i] = isbn.charAt(i) - '0';

        if (i % 2 == 0) {
            weight[i] = 1;
        } else {
            weight[i] = 3;
        }

        sum += number[i] * weight[i];
    }

    check = 10 - (sum % 10);

    if (check == 10) {
        check = 0;
    }

    System.out.printf("가중치 합계: %d\n", sum);
    System.out.printf("체크 기호: %d\n", check);

    System.out.printf("완성 ISBN: %s-%s-%s-%s-%d\n",
            isbn.substring(0, 3),
            isbn.substring(3, 5),
            isbn.substring(5, 11),
            isbn.substring(11, 12),
            check);
}
