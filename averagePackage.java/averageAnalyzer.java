package averagePackage;

public class averageAnalyzer {
    public void average(int[] arr) {

        // Compute average
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double average = sum / arr.length;

        // Identify numbers above average
        int count = 0;
        StringBuilder aboveAverage = new StringBuilder("Numbers Above Average: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > average) {
                aboveAverage.append(arr[i]).append(" ");
                count++;
            }
        }

        System.out.println("Average: " + average);
        System.out.println(aboveAverage.toString().trim() + " (" + count + ")");
    }
}