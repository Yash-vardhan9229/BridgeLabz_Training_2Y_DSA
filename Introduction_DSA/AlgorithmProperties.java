public class Problem1 {
    public static void main(String[] args) {
        int[] temp = {20, 25, 22, 24, 21};
        int sum = 0;

        for (int t : temp) {
            sum += t;
        }

        double avg = (double) sum / temp.length;
        System.out.println("Average = " + avg);
    }
}