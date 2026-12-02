public class NumberProcessor {

    public int sumPositiveEvens(int[] numbers) {
        if (numbers == null) { // Nhánh 1
            return 0;
        }
        int sum = 0;
        for (int num : numbers) { // Vòng lặp
            if (num > 0 && num % 2 == 0) { // Nhánh 2
                sum += num;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        NumberProcessor processor = new NumberProcessor();
        int[] sample = {1, 2, -4, 6, 3};
        System.out.println("Tổng các số chẵn dương: " + processor.sumPositiveEvens(sample));
    }
}
