public class Colculation {
    public static Montain maxHeight(Montain[] array){
        Montain max = array[0];

        for (int i = 0; i < array.length;i++){
            if (array[i].height > max.height){
                max =array[i];
            }
        }
        return max;
    }
    public static Montain[] max1000(Montain[] array){
        int count = 0;
        for (int i = 0; i < array.length;i++){
            if (array[i].height > 1000){
                count= count+1;
            }
        }
        Montain[] bolshe = new Montain[count];
        int k = 0;
        for (int i = 0; i < array.length;i++){
            if (array[i].height >1000){
                bolshe[k] = array[i];
                k=k+1;
            }
        }

        return bolshe;
    }
    public static void sortArray(Montain[] array){
        for (int i =0;i< array.length ;i++){
            for (int j =0; j < array.length -i-1;j++){
                if (array[j].height > array[j+1].height){

                    Montain aasdf = array[j];
                    array[j] =array[j+1];
                    array[j+1]=aasdf;
                }
            }
        }
    }
    public static Montain searchMonyain(Montain[] array, String gora){
        for ( int i = 0;i< array.length;i++){
            if (array[i].name.equalsIgnoreCase(gora)){
                return array[i];
            }

        }
     return null;
    }
    public  static  void izmenit(Montain array){
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Что хочешь изменить?");
        System.out.println("1  название");
        System.out.println("2  место");
        System.out.println("3  высоту");
        System.out.print("Введи номер: ");
        int vybor = scanner.nextInt();
        scanner.nextLine();

        if (vybor ==1){
            System.out.println("Названние ");
            array.name = scanner.nextLine();

        }
        if (vybor == 2){
            array.location = scanner.nextLine();
        }
        if (vybor == 2){
            array.height = scanner.nextDouble();

        }

    }
}
