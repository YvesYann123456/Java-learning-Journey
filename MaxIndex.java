import java.util.Scanner;

public class MaxIndex {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int []a=new int[10];

        for (int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }

        int max=a[0];
        int maxIndex=0;

        for (int i=1;i<a.length;i++){
            if (a[i]>max){
                max=a[i];
                maxIndex=i;
            }
        }
        System.out.println(max+" "+maxIndex);
        sc.close();
    }
}
