import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Montain[] mountains = new Montain[3];

        mountains[0] = new Montain("Эверест", "Гималаи", 8848.86);
        mountains[1] = new Montain("Казбек", "Кавказ", 5033.8);
        mountains[2] = new Montain("Чогори", "Китай", 8611.8);

        mountains[0].print();
        mountains[1].print();
        mountains[2].print();


        while (true){
            System.out.println(" ");
            System.out.println("Меню ");
            System.out.println("1 Показать все горы ");
            System.out.println("2 Самая высокая гора ");
            System.out.println("3 Горы выше 1000 м ");
            System.out.println("4 Отсортировать по высоте ");
            System.out.println("5 Найти гору по названию ");
            System.out.println("6 Редактировать гору");
            System.out.println("7 Выход");

            int qwer = input.nextInt();
            input.nextLine();

        if (qwer ==1 ){
            System.out.println("Все горы ");
            for (int a = 0 ; a < mountains.length;a++ ){
                mountains[a].print();
            }
        }
        if (qwer == 2){
            System.out.println(" ");
            Montain maxHeight = Colculation.maxHeight(mountains);
            maxHeight.print();
        }
        if (qwer == 3){
            System.out.println("Горы выше 1000");
             Montain[] vvishe = Colculation.max1000(mountains);
            for (int i = 0; i < vvishe.length;i++){
                vvishe[i].print();
            }

        }
        if (qwer == 4){

            System.out.println("Oтсортированы по высоте");
            Colculation.sortArray(mountains);


        }
        if (qwer == 5){
            System.out.println("Введи название горы ");
            String gora = input.nextLine();
            Montain zxc = Colculation.searchMonyain(mountains, gora);
            zxc.print();

        }
        if (qwer == 6){
            System.out.println("Какую гору изменить");
            String menr = input.nextLine();
            Montain bn = Colculation.searchMonyain(mountains,menr);

            System.out.println("Было");
            bn.print();
            Colculation.izmenit(bn);
            System.out.println("Стало");
            bn.print();
        }



        if (qwer ==7){
            System.out.println(" ");
            break;
        }
        }
    }
}
