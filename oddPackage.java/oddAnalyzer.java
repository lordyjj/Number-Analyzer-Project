package oddPackage;

public class oddAnalyzer {
    public void odd(int arr[]){

        int count = 0;

        System.out.print("Odd numbers: ");
            for(int i = 0; i < arr.length; i++){
                if(arr[i]%2!=0){
                  System.out.print(arr[i] + " ");
                  count++;
                }
            }
        System.out.println("("+ count + ")");
    } 
}
