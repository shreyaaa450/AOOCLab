import java.util.Scanner;

public class Arrays {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int[][] arr = new int[3][3];
        int[][] arr1 = new int[3][3];

        System.out.println("Enter array elements :");

    for(int i = 0 ; i < 3;i++) {
        for(int j = 0; j < 3; j++){
            arr[i][j] = sc.nextInt();
        }
    }

    for(int i = 0 ; i < 3;i++) {
        for(int j = 0; j < 3; j++){
            arr1[i][j] = sc.nextInt();
        }
    }

System.out.println("Array 1 :");
    for(int i = 0 ; i < 3;i++){ 
        for(int j = 0; j < 3; j++){
            System.out.print(arr[i][j] + " ");
        }
        System.out.println();
    }

System.out.println();
    System.out.println("Array 2 :");
    for(int i = 0 ; i < 3;i++){ 
        for(int j = 0; j < 3; j++){
            System.out.print(arr1[i][j] + " ");
        }
        System.out.println();
    }

//Addition 
    int[][] result = new int[3][3];
    for(int i = 0;i <3;i++){
        for(int j = 0; j < 3; j++){
            result[i][j] = arr[i][j] + arr1[i][j];
        }
    } 

    System.out.println("Addition :");
    for(int i = 0 ; i < 3;i++){ 
        for(int j = 0; j < 3;j++){
            System.out.print(result[i][j] + " ");
        }
        System.out.println();
    }

//Subtraction 

    for(int i = 0;i <3;i++){
        for(int j = 0; j < 3; j++){
            result[i][j] = arr[i][j] - arr1[i][j];
        }
    } 

    System.out.println("Subtraction :");
    for(int i = 0 ; i < 3;i++){ 
        for(int j = 0; j < 3;j++){
            System.out.print(result[i][j] + " ");
        }
        System.out.println();
    }

//Multiplication
 for(int i = 0;i <3;i++){
        for(int j = 0; j < 3; j++){
            result[i][j] = arr[i][j] * arr1[i][j];
        }
    } 

    System.out.println("Multiplication :");
    for(int i = 0 ; i < 3;i++){ 
        for(int j = 0; j < 3;j++){
            System.out.print(result[i][j] + " ");
        }
        System.out.println();
    }

}
}
    

