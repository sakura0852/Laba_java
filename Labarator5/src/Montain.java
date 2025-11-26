public class Montain {
    String name ;
    String location;
    double height ;


    public Montain(String name,String location ,double height ){
        this.name = name;
        this.location = location;
        this.height = height;

    }

    public void print(){
        System.out.println("Гора : "+ name);
        System.out.println("Место : "+ location);
        System.out.println("Высота : "+ height);
        System.out.println(" ");

    }
}
