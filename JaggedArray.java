import java.util.Scanner;
public class JaggedArray
{
 public static void main(String[] args)
 {
    Scanner sc = new Scanner(System.in);
    int[][] jaggedArray;
    int i,j;
    System.out.println("Enter number of rows for jaggedArray:");
    int numrow = sc.nextInt();
    jaggedArray = new int[numrow][];
    for(i=0;i<numrow;i++){
        System.out.println("Enter number of column for row "+i+":");
        int numcol = sc.nextInt();
        jaggedArray[i] = new int[numcol];
    }
    for(i=0;i<jaggedArray.length;i++){
        for(j=0;j<jaggedArray[i].length;j++){
            System.out.println("Enter number of elements at["+i+"]["+j+"]:");
            jaggedArray[i][j] = sc.nextInt();
        }
    }
    for(i=0;i<jaggedArray.length;i++){
        for(j=0;j<jaggedArray[i].length;j++){
            System.out.print(jaggedArray[i][j]+" ");
        }
        System.out.print("\n");
    }
  }
} 