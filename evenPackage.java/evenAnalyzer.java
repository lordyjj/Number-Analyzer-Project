package evenPackage;
public class evenAnalyzer {
    public void even(int arr[]){

        int count = 0;

        System.out.print("Even numbers: ");
            for(int i = 0; i < arr.length; i++){
                if(arr[i]%2==0){
                  System.out.print(arr[i] + " ");
                  count++;
                }
            }
        System.out.println("("+ count + ")");
    
}
}
