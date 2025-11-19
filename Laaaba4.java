import java.util.Scanner;
public  class Laaaba4 {

    public static void minMax( double[] array , int size , int[] min , int[] max){

        min[0] = 0 ;
        max[0] = 0 ;


        for (int i = 0 ; i < size ; i++){
            if (array[i] < array[min[0]]){
                min[0]  = i ;
            }

            if (array[i] > array[max[0]]){
                max[0]  = i ;
            }
        }
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Введите сколько элементов в массиве А ");
        int lenghtArrayA = input.nextInt();


        System.out.print("Введите сколько элементов в массиве B ");
        int lenghtArrayB = input.nextInt();

        System.out.print("Введите сколько элементов в массиве C ");
        int lenghtArrayC = input.nextInt();


        double[] arrayA = new double[lenghtArrayA] ;
        double[] arrayB = new double[lenghtArrayB] ;
        double[] arrayC = new double[lenghtArrayC] ;

        System.out.println("Введите " + lenghtArrayA + " элементов масссива А ");
        for (int i = 0 ; i < lenghtArrayA ; i++){
            arrayA[i]=input.nextInt();

        }

        System.out.println("Введите " + lenghtArrayB + " элементов масссива B ");
        for (int i = 0 ; i < lenghtArrayB ; i++){
            arrayB[i]=input.nextInt();

        }

        System.out.println("Введите " + lenghtArrayC + " элементов масссива C ");
        for (int i = 0 ; i < lenghtArrayC ; i++) {
            arrayC[i] = input.nextInt();

        }


        int[] minA = new int[1];
        int[] maxA = new int[1];
        int[] minB = new int[1];
        int[] maxB = new int[1];
        int[] minC = new int[1];
        int[] maxC = new int[1];


        minMax(arrayA, lenghtArrayA, minA, maxA);
        minMax(arrayB,lenghtArrayB,minB,maxB);
        minMax(arrayC,lenghtArrayC,minC,maxC );

        System.out.println(" Массив A:" + "\n минимальный элемент  " + arrayA[minA[0]] + "," + "\n максимальный  = " + arrayA[maxA[0]]);
        System.out.println(" ");
        System.out.println(" Массив B:" + "\n минимальный элемент  " + arrayB[minB[0]] + "," + "\n максимальный  = " + arrayB[maxB[0]]);
        System.out.println(" ");
        System.out.println(" Массив C:" + "\n минимальный элемент  " + arrayC[minC[0]] + "," + "\n максимальный  = " + arrayC[maxC[0]]);


    }



}
