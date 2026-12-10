import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
        arr[i] = scanner.nextInt();
        }
        for(int i = 0; i < n; i++){
            for (int j = 0; j < i; j++){
                if(arr[i] < arr[j]){
                    int c = arr[i];
                    arr[i] = arr[j];
                    arr[j] = c;
                }
            }
        }
        for(int i = 0; i < n; i++){
        System.out.print(arr[i] + " ");}
    }
}