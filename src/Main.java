public class Main {
    public static void main(String[] args) {
        Car car = new Car("Oq", "Cobalt", 13500.0, true);
        RightTriangle triangle = new RightTriangle(3.0, 4.0, 5.0);
        Person person = new Person("Jasur", 28, "Toshkent", "Dasturchi");

        System.out.println(car);
        System.out.println(triangle);
        System.out.println(person);
    }
}

// 1. Car klassi: rangi, modeli, narxi, avtomat yoki mexanik uzatma
class Car {
    String color;
    String model;
    double price;
    boolean isAutomatic; // true - avtomat, false - mexanik

    public Car(String color, String model, double price, boolean isAutomatic) {
        this.color = color;
        this.model = model;
        this.price = price;
        this.isAutomatic = isAutomatic;
    }

    public String getTransmissionType() {
        return isAutomatic ? "Avtomat" : "Mexanik";
    }

    @Override
    public String toString() {
        return "Car{model='" + model + "', rang='" + color + "', narx=" + price +
                ", uzatma='" + getTransmissionType() + "'}";
    }
}

// 2. To'g'ri burchakli uchburchak klassi: tomonlari atribut sifatida
class RightTriangle {
    double sideA;      // birinchi katet
    double sideB;      // ikkinchi katet
    double hypotenuse; // gipotenuza

    public RightTriangle(double sideA, double sideB, double hypotenuse) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.hypotenuse = hypotenuse;
    }

    @Override
    public String toString() {
        return "RightTriangle{sideA=" + sideA + ", sideB=" + sideB + ", hypotenuse=" + hypotenuse + "}";
    }
}

// 3. Person klassi: mantiqan mos atributlar bilan
class Person {
    String name;
    int age;
    String city;
    String occupation;

    public Person(String name, int age, String city, String occupation) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.occupation = occupation;
    }

    @Override
    public String toString() {
        return "Person{ism='" + name + "', yosh=" + age +
                ", shahar='" + city + "', kasb='" + occupation + "'}";
    }
}