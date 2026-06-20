package primePackage;

public class primeAnalyzer {

    public void prime(int[] arr) {

        int count = 0;

        System.out.print("Prime Numbers: ");

        for (int i = 0; i < arr.length; i++) {

            int c = 0;

            for (int j = 1; j <= arr[i]; j++) {
                if (arr[i] % j == 0) {
                    c++;
                }
            }

            if (c == 2) {
                System.out.print(arr[i] + " ");
                count++;
            }
        }

        System.out.println("(" + count + ")");
    }
}
