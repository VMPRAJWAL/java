import java.util.Scanner;
public class sumof2matrices{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the order of Matrices:");
        int r=scan.nextInt();
        int c=scan.nextInt();
        int a[][]=new int[r][c];
        int b[][]=new int[r][c];
        int result[][]=new int[r][c];
        System.out.println("Enter the elements of first matrix:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                a[i][j]=scan.nextInt();
            }
        }
        System.out.println("Enter the elements of second matrix:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                b[i][j]=scan.nextInt();
            }
        }
        System.out.println("The sum of two matrices is:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                result[i][j]=a[i][j]+b[i][j];
                System.out.print(result[i][j]+"  ");
            }
            System.out.println();
        }
        scan.close();
    }
}